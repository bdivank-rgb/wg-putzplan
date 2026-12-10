package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.FlatmateRequestDto;
import com.divank.wgputzplan.dto.FlatmateResponseDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.repository.FlatmateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FlatmateService {
   private final FlatmateRepository flatmateRepository;

   public FlatmateService(FlatmateRepository flatmateRepository){
       this.flatmateRepository=flatmateRepository;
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
       Optional<Flatmate> flatmateResp=flatmateRepository.findById(id);

       if(flatmateResp.isPresent()){
           return mapToDto(flatmateResp.get());
       }
       return null;
   }
   public FlatmateResponseDto renameFlatmate(Long id,FlatmateRequestDto requestDto){
       Optional<Flatmate> flatmateRe=flatmateRepository.findById(id);
       if(flatmateRe.isPresent()){
           Flatmate flatmate=flatmateRe.get();
           flatmate.setName(requestDto.getName());
           Flatmate updated=flatmateRepository.save(flatmate);
           return mapToDto(updated);
       }
       return null;
   }
   public Boolean deleteFlatmate(Long id){
      Boolean isFlatmate= flatmateRepository.existsById(id);

      if(!isFlatmate){
          return false;
      }
      flatmateRepository.deleteById(id);
      return true;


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
