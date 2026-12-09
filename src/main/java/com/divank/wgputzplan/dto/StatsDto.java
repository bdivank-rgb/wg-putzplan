package com.divank.wgputzplan.dto;

public class StatsDto {
    private String flatmateName;
    private long doneCount;
    private long openCount;

    public String getFlatmateName() {
        return flatmateName;
    }

    public void setFlatmateName(String flatmateName) {
        this.flatmateName = flatmateName;
    }

    public long getDoneCount() {
        return doneCount;
    }

    public void setDoneCount(long doneCount) {
        this.doneCount = doneCount;
    }

    public long getOpenCount() {
        return openCount;
    }

    public void setOpenCount(long openCount) {
        this.openCount = openCount;
    }
}
