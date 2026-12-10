package com.divank.wgputzplan.service;

import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository){
        this.assignmentRepository=assignmentRepository;
    }

    public void markDone(Long id){
        Assignment assignment=assignmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Assignment with id " + id + " not found"));
        assignment.setDone(true);
        assignment.setDoneAt(LocalDateTime.now());

        assignmentRepository.save(assignment);

    }
}
