package com.divank.wgputzplan.dto;

public class CleaningTaskRequestDto {

    private String name;
    private Long householdId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(Long householdId) {
        this.householdId = householdId;
    }
}
