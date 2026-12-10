package com.divank.wgputzplan.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CleaningTaskRequestDto {

    @NotBlank(message = "Name must not be blank")
    private String name;
    @NotNull(message = "HouseholdId is required")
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
