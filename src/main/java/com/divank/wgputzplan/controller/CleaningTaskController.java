package com.divank.wgputzplan.controller;


import com.divank.wgputzplan.dto.CleaningTaskRequestDto;
import com.divank.wgputzplan.dto.CleaningTaskResponseDto;
import com.divank.wgputzplan.service.CleaningTaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class CleaningTaskController {

    private final CleaningTaskService cleaningTaskService;

    public CleaningTaskController(CleaningTaskService cleaningTaskService){
        this.cleaningTaskService=cleaningTaskService;
    }

    @PostMapping
    public ResponseEntity<CleaningTaskResponseDto> addTask(@Valid @RequestBody CleaningTaskRequestDto cleaningTaskRequestDto){
        CleaningTaskResponseDto addedTask=cleaningTaskService.addTask(cleaningTaskRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedTask);
    }

    @GetMapping
    public ResponseEntity<List<CleaningTaskResponseDto>> getAllTasks(@RequestParam Long householdId){
       List<CleaningTaskResponseDto> taskList=cleaningTaskService.getAllTask(householdId);
       return ResponseEntity.ok(taskList);
    }

    @GetMapping("/{id}")
    public ResponseEntity <CleaningTaskResponseDto> getTask(@PathVariable Long id){
        CleaningTaskResponseDto responseTask=cleaningTaskService.getTask(id);
        return ResponseEntity.ok(responseTask);
    }
    @PutMapping("/{id}")
    public ResponseEntity <CleaningTaskResponseDto>  renameTask(@PathVariable Long id,@Valid @RequestBody CleaningTaskRequestDto requestDto){
        CleaningTaskResponseDto cleaningTaskResp=cleaningTaskService.renameTask(id,requestDto);
        return ResponseEntity.ok(cleaningTaskResp);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteTask(@PathVariable Long id){
        cleaningTaskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
