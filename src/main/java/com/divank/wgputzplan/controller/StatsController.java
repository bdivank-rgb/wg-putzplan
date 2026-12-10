package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.StatsDto;
import com.divank.wgputzplan.service.StatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatService statService;

    public StatsController(StatService statService){
        this.statService=statService;
    }

    @GetMapping
    public ResponseEntity<List<StatsDto>> getStats(@RequestParam Long householdId){
        List<StatsDto> stats=statService.getStats(householdId);
        return ResponseEntity.ok(stats);
    }
}
