package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlanService {

    private final FlatmateRepository flatmateRepository;
    private final CleaningTaskRepository cleaningTaskRepository;
    private final AssignmentRepository assignmentRepository;

    public PlanService(FlatmateRepository flatmateRepository,CleaningTaskRepository cleaningTaskRepository,AssignmentRepository assignmentRepository){
        this.flatmateRepository=flatmateRepository;
        this.cleaningTaskRepository=cleaningTaskRepository;
        this.assignmentRepository=assignmentRepository;
    }

    public List<PlanEntryDto> getPlan(int week,Long householdId){
        List<Assignment> assignments=assignmentRepository.findByWeekAndHouseholdId(week,householdId);

        if(assignments.isEmpty()){
            List<Flatmate> flatmateList=flatmateRepository.findByHouseholdId(householdId);
            List<CleaningTask> taskList=cleaningTaskRepository.findByHouseholdId(householdId);

            if(flatmateList.isEmpty()){
                return new ArrayList<>();
            }

            assignments=new ArrayList<>();

            for(int i=0;i<taskList.size();i++){
                CleaningTask task=taskList.get(i);
                int flatmateIndex=(i+week) % flatmateList.size();
                Flatmate flatmate=flatmateList.get(flatmateIndex);
                Assignment assignment=new Assignment();
                assignment.setTask(task);
                assignment.setFlatmate(flatmate);
                assignment.setWeek(week);
                assignment.setDone(false);
                assignment.setHousehold(flatmate.getHousehold());

                Assignment saved=assignmentRepository.save(assignment);
                assignments.add(saved);

            }
        }

        List<PlanEntryDto> result=new ArrayList<>();
        for(Assignment assignment : assignments){
            PlanEntryDto entry=new PlanEntryDto();

            entry.setAssignmentId(assignment.getId());
            entry.setTaskName(assignment.getTask().getName());
            entry.setFlatmateName(assignment.getFlatmate().getName());
            entry.setDone(assignment.isDone());
            result.add(entry);
        }
        return result;
    }
}
