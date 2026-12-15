package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.EditWeekEntryDto;
import com.divank.wgputzplan.dto.EditWeekRequestDto;
import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class PlanService {
    private static final LocalDate ROTATION_START=LocalDate.of(2024,1,1);

    private final FlatmateRepository flatmateRepository;
    private final CleaningTaskRepository cleaningTaskRepository;
    private final AssignmentRepository assignmentRepository;

    public PlanService(FlatmateRepository flatmateRepository,CleaningTaskRepository cleaningTaskRepository,AssignmentRepository assignmentRepository){
        this.flatmateRepository=flatmateRepository;
        this.cleaningTaskRepository=cleaningTaskRepository;
        this.assignmentRepository=assignmentRepository;
    }

    // synchronized: only one request at a time may check "is there a plan?" and create it.
    // Without it, two people opening the app at the same moment both created this week's plan (duplicates).
    public synchronized List<PlanEntryDto> getPlan(LocalDate date, Long householdId,boolean save){
            if (date == null) {
                date = LocalDate.now();
            }

            LocalDate weekStart=toWeekStart(date);
        int index=weekIndex(weekStart);
        List<Assignment> assignments=assignmentRepository.findByWeekStartAndHouseholdId(weekStart,householdId);

        if(assignments.isEmpty()){
            List<Flatmate> flatmateList=flatmateRepository.findByHouseholdId(householdId);
            List<CleaningTask> taskList=cleaningTaskRepository.findByHouseholdId(householdId);

            if(flatmateList.isEmpty()){
                return new ArrayList<>();
            }

            assignments=new ArrayList<>();

            // Who had each chore last week (taskId -> flatmateId)
            Map<Long, Long> lastWeek = previousWeekFlatmates(weekStart, householdId);

            for(int i=0;i<taskList.size();i++){
                CleaningTask task=taskList.get(i);
                int flatmateIndex=nextFlatmateIndex(flatmateList, lastWeek.get(task.getId()));
                if(flatmateIndex < 0){
                    // New WG, new chore, or last week's person left: use the formula
                    flatmateIndex=(i+index) % flatmateList.size();
                }
                Flatmate flatmate=flatmateList.get(flatmateIndex);
                Assignment assignment=new Assignment();
                assignment.setTask(task);
                assignment.setFlatmate(flatmate);
                assignment.setWeekStart(weekStart);
                assignment.setDone(false);
                assignment.setHousehold(flatmate.getHousehold());

                if(save){
                    Assignment saved=assignmentRepository.save(assignment);
                    assignments.add(saved);

                }
                else{
                    assignments.add(assignment);
                }


            }
        }

        List<PlanEntryDto> result=new ArrayList<>();
        for(Assignment assignment : assignments){
            PlanEntryDto entry=new PlanEntryDto();

            entry.setAssignmentId(assignment.getId());
            entry.setTaskName(assignment.getTask().getName());
            entry.setFlatmateName(assignment.getFlatmate().getName());
            entry.setDone(assignment.isDone());
            entry.setFlatmateId(assignment.getFlatmate().getId());
            entry.setTaskId(assignment.getTask().getId());
            result.add(entry);
        }
        return result;
    }
    public Map<LocalDate, List<PlanEntryDto>> previewPlan(Long householdId) {
        Map<LocalDate, List<PlanEntryDto>> result = new LinkedHashMap<>();
        LocalDate monday = LocalDate.now().with(DayOfWeek.MONDAY);

        for (int w = 0; w < 4; w++) {
            LocalDate week = monday.plusWeeks(w);
            result.put(week, getPlan(week, householdId, false));
        }
        return result;
    }
    // Lets the WG change who does which chore in one week (this week or a future week).
    // Weeks after that keep the normal rotation.
    @Transactional
    public List<PlanEntryDto> editWeek(EditWeekRequestDto request) {
        Long householdId = request.getHouseholdId();
        LocalDate weekStart = toWeekStart(request.getWeekStart());

        if (weekStart.isBefore(toWeekStart(LocalDate.now()))) {
            throw new IllegalArgumentException("Past weeks can not be changed");
        }

        // Make sure the week is saved in the database (future weeks are only a preview until now)
        getPlan(weekStart, householdId, true);

        Map<Long, Assignment> assignmentByTaskId = new LinkedHashMap<>();
        for (Assignment assignment : assignmentRepository.findByWeekStartAndHouseholdId(weekStart, householdId)) {
            assignmentByTaskId.put(assignment.getTask().getId(), assignment);
        }

        for (EditWeekEntryDto entry : request.getEntries()) {
            Assignment assignment = assignmentByTaskId.get(entry.getTaskId());
            if (assignment == null) {
                throw new ResourceNotFoundException("Task with id " + entry.getTaskId() + " is not in this week's plan");
            }

            Flatmate flatmate = flatmateRepository.findById(entry.getFlatmateId())
                    .orElseThrow(() -> new ResourceNotFoundException("Flatmate with id " + entry.getFlatmateId() + " not found"));
            if (!Objects.equals(flatmate.getHousehold().getId(), householdId)) {
                throw new IllegalArgumentException("Flatmate with id " + entry.getFlatmateId() + " is not in this WG");
            }

            // Only reset "done" when the chore really goes to another person
            if (!Objects.equals(assignment.getFlatmate().getId(), flatmate.getId())) {
                assignment.setFlatmate(flatmate);
                assignment.setDone(false);
                assignment.setDoneAt(null);
                assignmentRepository.save(assignment);
            }
        }

        return getPlan(weekStart, householdId, false);
    }

    // Last week's plan as taskId -> flatmateId, so the rotation continues from it
    // (also after someone edited a week by hand).
    // Saved weeks are read from the database. Weeks from now on that are not saved yet
    // are calculated (only a few weeks deep, because older weeks are never calculated).
    private Map<Long, Long> previousWeekFlatmates(LocalDate weekStart, Long householdId) {
        LocalDate previousWeek = weekStart.minusWeeks(1);
        Map<Long, Long> result = new HashMap<>();

        List<Assignment> saved = assignmentRepository.findByWeekStartAndHouseholdId(previousWeek, householdId);
        if (!saved.isEmpty()) {
            for (Assignment assignment : saved) {
                result.put(assignment.getTask().getId(), assignment.getFlatmate().getId());
            }
        } else if (!previousWeek.isBefore(toWeekStart(LocalDate.now()))) {
            for (PlanEntryDto entry : getPlan(previousWeek, householdId, false)) {
                result.put(entry.getTaskId(), entry.getFlatmateId());
            }
        }
        return result;
    }

    // The person after the one who had the chore last week. -1 if there is no one to continue from.
    private int nextFlatmateIndex(List<Flatmate> flatmateList, Long lastFlatmateId) {
        if (lastFlatmateId == null) {
            return -1;
        }
        for (int i = 0; i < flatmateList.size(); i++) {
            if (flatmateList.get(i).getId().equals(lastFlatmateId)) {
                return (i + 1) % flatmateList.size();
            }
        }
        return -1;
    }

    private LocalDate toWeekStart(LocalDate date){
        return date.with(DayOfWeek.MONDAY);
    }

    private int weekIndex(LocalDate weekStart) {
        return (int) ChronoUnit.WEEKS.between(ROTATION_START, weekStart);
    }
    @Transactional
    public void resetCurrentWeekIfNothingDone(Long householdId) {
        LocalDate weekStart = toWeekStart(LocalDate.now());
        if (!assignmentRepository.existsByHouseholdIdAndWeekStartAndDoneTrue(householdId, weekStart)) {
            assignmentRepository.deleteByHouseholdIdAndWeekStart(householdId, weekStart);
        }
    }



}
