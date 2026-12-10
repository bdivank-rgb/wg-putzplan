package com.divank.wgputzplan.controller;


import com.divank.wgputzplan.dto.CleaningTaskRequestDto;
import com.divank.wgputzplan.dto.CleaningTaskResponseDto;
import com.divank.wgputzplan.service.CleaningTaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/task")
public class CleaningTaskController {

    private final CleaningTaskService cleaningTaskService;

    public CleaningTaskController(CleaningTaskService cleaningTaskService){
        this.cleaningTaskService=cleaningTaskService;
    }

    @PostMapping("/addTask")
    public ResponseEntity<CleaningTaskResponseDto> addTask(@RequestBody CleaningTaskRequestDto cleaningTaskRequestDto){
        CleaningTaskResponseDto addedTask=cleaningTaskService.addTask(cleaningTaskRequestDto);
        if(addedTask==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(addedTask);
    }

    @GetMapping("/getAllTask")
    public ResponseEntity<List<CleaningTaskResponseDto>> getAllTasks(@RequestParam Long householdId){
       List<CleaningTaskResponseDto> taskList=cleaningTaskService.getAllTask(householdId);
       return ResponseEntity.ok(taskList);
    }

    @GetMapping("/getTask/{id}")
    public ResponseEntity <CleaningTaskResponseDto> getTask(@PathVariable Long id){
        CleaningTaskResponseDto responseTask=cleaningTaskService.getTask(id);
        if(responseTask==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(responseTask);
    }
    @PutMapping("/renameTask/{id}")
    public ResponseEntity <CleaningTaskResponseDto>  renameTask(@PathVariable Long id,@RequestBody CleaningTaskRequestDto requestDto){
        CleaningTaskResponseDto cleaningTaskResp=cleaningTaskService.renameTask(id,requestDto);
        if(cleaningTaskResp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cleaningTaskResp);

    }
    @DeleteMapping("/deleteTask/{id}")
    public ResponseEntity <String> deleteTask(@PathVariable Long id){
        boolean deletedTask=cleaningTaskService.deleteTask(id);
        if(!deletedTask){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }

}
