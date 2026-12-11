package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.CleaningTaskRequestDto;
import com.divank.wgputzplan.dto.CleaningTaskResponseDto;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Household;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import com.divank.wgputzplan.repository.HouseholdRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CleaningTaskService {
    private final CleaningTaskRepository cleaningTaskRepository;
    private final HouseholdRepository householdRepository;
    private final AssignmentRepository assignmentRepository;
    private final PlanService planService;

    public CleaningTaskService(CleaningTaskRepository cleaningTaskRepository,HouseholdRepository householdRepository,AssignmentRepository assignmentRepository,PlanService planService){
        this.cleaningTaskRepository=cleaningTaskRepository;
        this.householdRepository=householdRepository;
        this.assignmentRepository=assignmentRepository;
        this.planService=planService;
    }

    public CleaningTaskResponseDto addTask(CleaningTaskRequestDto taskRequest){
        CleaningTask cleaningTask=mapToEntity(taskRequest);
        cleaningTask.setCreatedAt(LocalDateTime.now());
        Household household=householdRepository.findById(taskRequest.getHouseholdId())
                .orElseThrow(()-> new ResourceNotFoundException("Household with id " + taskRequest.getHouseholdId() + " not found"));

        cleaningTask.setHousehold(household);

        CleaningTask taskResp=cleaningTaskRepository.save(cleaningTask);
        planService.resetCurrentWeekIfNothingDone(household.getId());

        return mapToDto(taskResp);
    }

    public List<CleaningTaskResponseDto> getAllTask(Long householdId){
        List<CleaningTask> cleaningList=cleaningTaskRepository.findByHouseholdId(householdId);
        return cleaningList.stream().map(this::mapToDto).toList();
    }

    public CleaningTaskResponseDto getTask(Long id){
        CleaningTask taskResp=cleaningTaskRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Task with id " + id + " not found"));
                return mapToDto(taskResp);
    }
    public CleaningTaskResponseDto renameTask(Long id,CleaningTaskRequestDto taskRequest){
        CleaningTask taskResp=cleaningTaskRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Task with id" + id +  "not found"));
        taskResp.setName(taskRequest.getName());
        CleaningTask updated=cleaningTaskRepository.save(taskResp);
        return mapToDto(updated);
    }
    @Transactional
    public void deleteTask(Long id){
       CleaningTask task= cleaningTaskRepository.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Task with id " + id + " not found"));
        Long householdId = task.getHousehold().getId();
        assignmentRepository.deleteByTask(task);
        cleaningTaskRepository.delete(task);
        planService.resetCurrentWeekIfNothingDone(householdId);
    }

    public CleaningTask mapToEntity(CleaningTaskRequestDto taskRequest){
        CleaningTask cleaningTask=new CleaningTask();

        cleaningTask.setName(taskRequest.getName());

        return cleaningTask;
    }
    public CleaningTaskResponseDto mapToDto(CleaningTask cleaningTask){
        CleaningTaskResponseDto taskResponse=new CleaningTaskResponseDto();

        taskResponse.setName(cleaningTask.getName());
        taskResponse.setId(cleaningTask.getId());
        taskResponse.setCreatedAt(cleaningTask.getCreatedAt());

        return taskResponse;

    }

}
