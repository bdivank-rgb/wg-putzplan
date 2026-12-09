package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.service.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/plan")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService){
        this.planService=planService;
    }

    @GetMapping("/rotation")
    public ResponseEntity <List<PlanEntryDto>> getPlan(@RequestParam int week,@RequestParam Long householdId){
        List<PlanEntryDto> entryTask=planService.getPlan(week,householdId);
        return ResponseEntity.ok(entryTask);
    }
}
