package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.EditWeekRequestDto;
import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plan")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService){
        this.planService=planService;
    }

    @GetMapping
    public ResponseEntity <List<PlanEntryDto>> getPlan(@RequestParam (required = false) LocalDate date, @RequestParam Long householdId){
        List<PlanEntryDto> entryTask=planService.getPlan(date,householdId,true);
        return ResponseEntity.ok(entryTask);
    }
    @GetMapping("/preview")
    public ResponseEntity <Map<LocalDate,List<PlanEntryDto>>> previewPlan(@RequestParam Long householdId){
        return ResponseEntity.ok(planService.previewPlan(householdId));
    }
    @PutMapping("/week")
    public ResponseEntity<List<PlanEntryDto>> editWeek(@Valid @RequestBody EditWeekRequestDto request){
        return ResponseEntity.ok(planService.editWeek(request));
    }
}
