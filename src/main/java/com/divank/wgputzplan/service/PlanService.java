package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.repository.CleaningTaskRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlanService {

    private final FlatmateRepository flatmateRepository;
    private final CleaningTaskRepository cleaningTaskRepository;

    public PlanService(FlatmateRepository flatmateRepository,CleaningTaskRepository cleaningTaskRepository){
        this.flatmateRepository=flatmateRepository;
        this.cleaningTaskRepository=cleaningTaskRepository;
    }

    public List<PlanEntryDto> getPlan(int week){
        List<Flatmate> flatmateList=flatmateRepository.findAll();
        List<CleaningTask> taskList=cleaningTaskRepository.findAll();

        List<PlanEntryDto> result=new ArrayList<>();

        if(flatmateList.isEmpty()){
            return null;
        }
        for(int i =0;i<taskList.size();i++){
            CleaningTask task=taskList.get(i);
            int flatmateIndex =(i+week) % flatmateList.size();
            Flatmate flatmate=flatmateList.get(flatmateIndex);
            PlanEntryDto entry=new PlanEntryDto();
            entry.setTaskName(task.getName());
            entry.setFlatmateName(flatmate.getName());
            result.add(entry);
        }
        return result;

    }
}
