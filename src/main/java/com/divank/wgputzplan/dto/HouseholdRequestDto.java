package com.divank.wgputzplan.dto;

import jakarta.validation.constraints.NotBlank;

public class HouseholdRequestDto {
    @NotBlank(message = "Name must not be blank")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
