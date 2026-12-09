package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.StatsDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StatService {

    private final FlatmateRepository flatmateRepository;
    private final AssignmentRepository assignmentRepository;

    public StatService(FlatmateRepository flatmateRepository,AssignmentRepository assignmentRepository){
        this.flatmateRepository=flatmateRepository;
        this.assignmentRepository=assignmentRepository;
    }

    public List<StatsDto> getStats(){
        List<Flatmate> flatmateList=flatmateRepository.findAll();
        List<StatsDto> resultList=new ArrayList<>();

        for(Flatmate flatmate:flatmateList){
            StatsDto stats=new StatsDto();

            stats.setFlatmateName(flatmate.getName());
            stats.setDoneCount(assignmentRepository.countByFlatmateAndDone(flatmate,true));
            stats.setOpenCount(assignmentRepository.countByFlatmateAndDone(flatmate,false));
            resultList.add(stats);



        }
        return resultList;
    }
}
