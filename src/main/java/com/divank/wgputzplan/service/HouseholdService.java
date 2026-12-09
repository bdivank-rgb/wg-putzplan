package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.HouseholdRequestDto;
import com.divank.wgputzplan.dto.HouseholdResponseDto;
import com.divank.wgputzplan.entity.Household;
import com.divank.wgputzplan.repository.HouseholdRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class HouseholdService {

    private final HouseholdRepository householdRepository;

    public HouseholdService(HouseholdRepository householdRepository){
        this.householdRepository=householdRepository;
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
    public HouseholdResponseDto mapToDto(Household household){
        HouseholdResponseDto dto=new HouseholdResponseDto();
        dto.setName(household.getName());
        dto.setId(household.getId());
        dto.setInviteCode(household.getInviteCode());
        dto.setCreatedAt(household.getCreatedAt());
        return dto;
    }
}
