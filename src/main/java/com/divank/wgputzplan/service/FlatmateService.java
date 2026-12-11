package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.FlatmateRequestDto;
import com.divank.wgputzplan.dto.FlatmateResponseDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.AssignmentRepository;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlatmateService {
   private final FlatmateRepository flatmateRepository;
   private final AssignmentRepository assignmentRepository;
    private final PlanService planService;

   public FlatmateService(FlatmateRepository flatmateRepository,AssignmentRepository assignmentRepository,PlanService planService){
       this.flatmateRepository=flatmateRepository;
       this.assignmentRepository=assignmentRepository;
       this.planService=planService;
   }

   public FlatmateResponseDto addFlatmate(FlatmateRequestDto requestDto){
       Flatmate flatmate=mapToEntity(requestDto);

       flatmate.setCreatedAt(LocalDateTime.now());

       Flatmate flatmateResp=flatmateRepository.save(flatmate);

       return mapToDto(flatmateResp);


   }
   public List<FlatmateResponseDto> getAllFlatmates(Long householdId){
       List<Flatmate> flatmateList=flatmateRepository.findByHouseholdId(householdId);
       return flatmateList.stream().map(this::mapToDto).toList();
   }
   public FlatmateResponseDto getFlatmate( Long id){
       Flatmate flatmateResp=flatmateRepository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("Flatmate with id " + id + " not found"));

       return mapToDto(flatmateResp);
   }
   public FlatmateResponseDto renameFlatmate(Long id,FlatmateRequestDto requestDto){
       Flatmate flatmateRe=flatmateRepository.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Flatmate with id " + id + " not found"));

           flatmateRe.setName(requestDto.getName());
           Flatmate updated=flatmateRepository.save(flatmateRe);
           return mapToDto(updated);


   }
   public void deleteFlatmate(Long id){
      Flatmate flatmate= flatmateRepository.findById(id)
              .orElseThrow(()-> new ResourceNotFoundException("Flatmate with id " + id + " not found"));
       Long householdId = flatmate.getHousehold().getId();
       assignmentRepository.deleteByFlatmate(flatmate);
       planService.resetCurrentWeekIfNothingDone(householdId);

      flatmateRepository.delete(flatmate);



   }
   private Flatmate mapToEntity(FlatmateRequestDto requestDto){
       Flatmate flatmate=new Flatmate();

       flatmate.setName(requestDto.getName());

       return flatmate;

   }
   private FlatmateResponseDto mapToDto(Flatmate flatmate){
       FlatmateResponseDto responseDto=new FlatmateResponseDto();

       responseDto.setName(flatmate.getName());
       responseDto.setId(flatmate.getId());
       responseDto.setCreatedAt(flatmate.getCreatedAt());

       return responseDto;
   }

}
