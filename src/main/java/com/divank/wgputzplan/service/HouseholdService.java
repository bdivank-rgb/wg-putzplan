package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.FlatmateResponseDto;
import com.divank.wgputzplan.dto.HouseholdRequestDto;
import com.divank.wgputzplan.dto.HouseholdResponseDto;
import com.divank.wgputzplan.dto.JoinRequestDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.entity.Household;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.FlatmateRepository;
import com.divank.wgputzplan.repository.HouseholdRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class HouseholdService {

    private final HouseholdRepository householdRepository;
    private final FlatmateRepository flatmateRepository;
    private final PlanService planService;

    public HouseholdService(HouseholdRepository householdRepository,FlatmateRepository flatmateRepository,PlanService planService){
        this.householdRepository=householdRepository;
        this.flatmateRepository=flatmateRepository;
        this.planService=planService;
    }

    private String generateInviteCode(){
        String chars="ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random random=new Random();
        StringBuilder code=new StringBuilder("WG-");

        for(int i =0;i<4;i++){
            int index=random.nextInt(chars.length());
            code.append(chars.charAt(index));
        }
        return code.toString();
    }
    public HouseholdResponseDto createHousehold(HouseholdRequestDto request){
        Household household=new Household();
        household.setName(request.getName());
        household.setInviteCode(generateInviteCode());
        household.setCreatedAt(LocalDateTime.now());

       Household saved= householdRepository.save(household);
       return mapToDto(saved);
    }
    public HouseholdResponseDto getHousehold(Long id){
        Household household=householdRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(("Household with id " + id + " not found")));
        return mapToDto(household);
        
    }
    public HouseholdResponseDto getHouseholdByInviteCode(String inviteCode){
        Household household=householdRepository.findByInviteCode(inviteCode)
                .orElseThrow(()-> new ResourceNotFoundException(("Household with invite code " + inviteCode + " not found")));
        return mapToDto(household);

    }

    public HouseholdResponseDto mapToDto(Household household){
        HouseholdResponseDto dto=new HouseholdResponseDto();
        dto.setName(household.getName());
        dto.setId(household.getId());
        dto.setInviteCode(household.getInviteCode());
        dto.setCreatedAt(household.getCreatedAt());
        return dto;
    }
    public FlatmateResponseDto joinHousehold(JoinRequestDto joinRequest){
        Household household=householdRepository.findByInviteCode(joinRequest.getInviteCode())
                .orElseThrow(()-> new ResourceNotFoundException("Household with invite code " + joinRequest.getInviteCode() + " not found"));

        Flatmate flatmate=new Flatmate();
        flatmate.setName(joinRequest.getName());
        flatmate.setCreatedAt(LocalDateTime.now());
        flatmate.setHousehold(household);

        Flatmate saved=flatmateRepository.save(flatmate);
        planService.resetCurrentWeekIfNothingDone(household.getId());

        FlatmateResponseDto responseDto=new FlatmateResponseDto();
        responseDto.setName(saved.getName());
        responseDto.setId(saved.getId());
        responseDto.setCreatedAt(saved.getCreatedAt());
        responseDto.setHouseholdId(household.getId());

        return responseDto;
    }
}
