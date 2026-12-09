package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.HouseholdRequestDto;
import com.divank.wgputzplan.dto.HouseholdResponseDto;
import com.divank.wgputzplan.service.HouseholdService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/household")
public class HouseholdController {

    private final HouseholdService householdService;

    public HouseholdController(HouseholdService householdService){
        this.householdService=householdService;
    }
    @PostMapping
    public ResponseEntity<HouseholdResponseDto> createHousehold(@RequestBody HouseholdRequestDto requestDto){
        HouseholdResponseDto saved=householdService.createHousehold(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);

    }
}
