package com.divank.wgputzplan.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

// Body of PUT /api/plan/week: the new chore assignments for one week.
public class EditWeekRequestDto {

    @NotNull(message = "HouseholdId is required")
    private Long householdId;
    @NotNull(message = "WeekStart is required")
    private LocalDate weekStart;
    @NotEmpty(message = "Entries must not be empty")
    private List<@Valid EditWeekEntryDto> entries;

    public Long getHouseholdId() {
        return householdId;
    }

    public void setHouseholdId(Long householdId) {
        this.householdId = householdId;
    }

    public LocalDate getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(LocalDate weekStart) {
        this.weekStart = weekStart;
    }

    public List<EditWeekEntryDto> getEntries() {
        return entries;
    }

    public void setEntries(List<EditWeekEntryDto> entries) {
        this.entries = entries;
    }
}
