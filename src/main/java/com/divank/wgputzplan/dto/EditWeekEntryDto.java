package com.divank.wgputzplan.dto;

import jakarta.validation.constraints.NotNull;

// One line of an edited week: this chore goes to this flatmate.
public class EditWeekEntryDto {

    @NotNull(message = "TaskId is required")
    private Long taskId;
    @NotNull(message = "FlatmateId is required")
    private Long flatmateId;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getFlatmateId() {
        return flatmateId;
    }

    public void setFlatmateId(Long flatmateId) {
        this.flatmateId = flatmateId;
    }
}
