package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public List<PlanEntryDto> getPlan(LocalDate date, Long householdId,boolean save){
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

            for(int i=0;i<taskList.size();i++){
                CleaningTask task=taskList.get(i);
                int flatmateIndex=(i+index) % flatmateList.size();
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
