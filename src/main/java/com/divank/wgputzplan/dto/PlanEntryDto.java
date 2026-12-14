package com.divank.wgputzplan.dto;

public class PlanEntryDto {

    private String taskName;
    private String flatmateName;
    private Long assignmentId;
    private boolean done;
    private Long flatmateId;
    private Long taskId;

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getFlatmateName() {
        return flatmateName;
    }

    public void setFlatmateName(String flatmateName) {
        this.flatmateName = flatmateName;
    }

    public Long getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(Long assignmentId) {
        this.assignmentId = assignmentId;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public Long getFlatmateId() {
        return flatmateId;
    }

    public void setFlatmateId(Long flatmateId) {
        this.flatmateId = flatmateId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
}
