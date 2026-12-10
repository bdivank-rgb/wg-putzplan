package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.FlatmateRequestDto;
import com.divank.wgputzplan.dto.FlatmateResponseDto;
import com.divank.wgputzplan.service.FlatmateService;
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

    @PostMapping("/add")
    public ResponseEntity<FlatmateResponseDto> addFlatmate(@RequestBody FlatmateRequestDto flatmateRequestDto){
        FlatmateResponseDto addedFlatmate=flatmateService.addFlatmate(flatmateRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(addedFlatmate);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<FlatmateResponseDto>> getAllFlatmates(@RequestParam Long householdId){
       List <FlatmateResponseDto> flatmateList=flatmateService.getAllFlatmates(householdId);
       return ResponseEntity.ok(flatmateList);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity <FlatmateResponseDto> getFlatmate(@PathVariable Long id){
        FlatmateResponseDto flatmateResp=flatmateService.getFlatmate(id);
        if(flatmateResp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(flatmateResp);

    }
    @PutMapping("/rename/{id}")
    public ResponseEntity <FlatmateResponseDto> renameFlatmate(@PathVariable Long id,@RequestBody FlatmateRequestDto requestDto){
        FlatmateResponseDto flatmateResp=flatmateService.renameFlatmate(id,requestDto);
        if(flatmateResp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(flatmateResp);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity <String> deleteFlatmate(@PathVariable Long id){
        boolean deleted=flatmateService.deleteFlatmate(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");

    }

}
