package com.divank.wgputzplan.service;

import com.divank.wgputzplan.repository.AssignmentRepository;
import org.springframework.stereotype.Service;
import com.divank.wgputzplan.entity.Assignment;
import java.util.Optional;

import java.time.LocalDateTime;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository){
        this.assignmentRepository=assignmentRepository;
    }

    public boolean markDone(Long id){
        Optional<Assignment> doneAssig=assignmentRepository.findById(id);
        if(doneAssig.isEmpty()){
            return false;
        }
        Assignment assignment=doneAssig.get();
        assignment.setDone(true);
        assignment.setDoneAt(LocalDateTime.now());

        assignmentRepository.save(assignment);
        return true;
    }
}
