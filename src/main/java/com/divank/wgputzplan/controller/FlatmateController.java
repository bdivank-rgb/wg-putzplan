package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.FlatmateRequestDto;
import com.divank.wgputzplan.dto.FlatmateResponseDto;
import com.divank.wgputzplan.service.FlatmateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/flatmates")
public class FlatmateController {
    private final FlatmateService flatmateService;

    public FlatmateController(FlatmateService flatmateService){
        this.flatmateService=flatmateService;
    }

    @PostMapping
    public ResponseEntity<FlatmateResponseDto> addFlatmate(@Valid @RequestBody FlatmateRequestDto flatmateRequestDto){
        FlatmateResponseDto addedFlatmate=flatmateService.addFlatmate(flatmateRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedFlatmate);
    }

    @GetMapping
    public ResponseEntity<List<FlatmateResponseDto>> getAllFlatmates(@RequestParam Long householdId){
       List <FlatmateResponseDto> flatmateList=flatmateService.getAllFlatmates(householdId);
       return ResponseEntity.ok(flatmateList);
    }

    @GetMapping("/{id}")
    public ResponseEntity <FlatmateResponseDto> getFlatmate(@PathVariable Long id){
        FlatmateResponseDto flatmateResp=flatmateService.getFlatmate(id);
        return ResponseEntity.ok(flatmateResp);

    }
    @PutMapping("/{id}")
    public ResponseEntity <FlatmateResponseDto> renameFlatmate(@PathVariable Long id,@Valid @RequestBody FlatmateRequestDto requestDto){
        FlatmateResponseDto flatmateResp=flatmateService.renameFlatmate(id,requestDto);
        return ResponseEntity.ok(flatmateResp);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteFlatmate(@PathVariable Long id){
         flatmateService.deleteFlatmate(id);
        return ResponseEntity.noContent().build();

    }

}
