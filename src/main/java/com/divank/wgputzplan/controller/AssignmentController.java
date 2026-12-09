package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.service.AssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService){
        this.assignmentService=assignmentService;
    }

    @PutMapping("/{id}/done")
    public ResponseEntity<String> markDone(@PathVariable Long id){
        boolean assigCom=assignmentService.markDone(id);
        if(!assigCom){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Marked As Done");
    }
}
