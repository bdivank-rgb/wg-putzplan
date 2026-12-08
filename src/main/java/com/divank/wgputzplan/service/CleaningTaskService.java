package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.CleaningTaskRequestDto;
import com.divank.wgputzplan.dto.CleaningTaskResponseDto;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CleaningTaskService {
    private final CleaningTaskRepository cleaningTaskRepository;

    public CleaningTaskService(CleaningTaskRepository cleaningTaskRepository){
        this.cleaningTaskRepository=cleaningTaskRepository;
    }

    public CleaningTaskResponseDto addTask(CleaningTaskRequestDto taskRequest){
        CleaningTask cleaningTask=mapToEntity(taskRequest);
        cleaningTask.setCreatedAt(LocalDateTime.now());

        CleaningTask taskResp=cleaningTaskRepository.save(cleaningTask);

        return mapToDto(taskResp);
    }

    public List<CleaningTaskResponseDto> getAllTask(){
        List<CleaningTask> cleaningList=cleaningTaskRepository.findAll();
        return cleaningList.stream().map(this::mapToDto).toList();
    }

    public CleaningTaskResponseDto getTask(Long id){
        Optional<CleaningTask> taskResp=cleaningTaskRepository.findById(id);

        if(taskResp.isPresent()){
            return mapToDto(taskResp.get());

        }
        return null;
    }
    public CleaningTaskResponseDto renameTask(Long id,CleaningTaskRequestDto taskRequest){
        Optional<CleaningTask> taskResp=cleaningTaskRepository.findById(id);
        if(taskResp.isPresent()){
            CleaningTask cleaningTask=taskResp.get();
            cleaningTask.setName(taskRequest.getName());
            CleaningTask updated=cleaningTaskRepository.save(cleaningTask);
            return mapToDto(updated);
        }
        return null;
    }
    public Boolean deleteTask(Long id){
       Boolean isDeleted= cleaningTaskRepository.existsById(id);
        if(!isDeleted){
           return false;
        }
        cleaningTaskRepository.deleteById(id);
        return true;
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
