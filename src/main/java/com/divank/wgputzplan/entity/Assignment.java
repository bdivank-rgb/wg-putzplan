package com.divank.wgputzplan.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Assignment {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="household_id")
    private Household household;


    @ManyToOne
    @JoinColumn(name="task_id")
    private CleaningTask task;

    @ManyToOne
    @JoinColumn(name="flatmate_id")
    private Flatmate flatmate;

    private int week;
    private boolean done;
    private LocalDateTime doneAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CleaningTask getTask() {
        return task;
    }

    public void setTask(CleaningTask task) {
        this.task = task;
    }

    public Flatmate getFlatmate() {
        return flatmate;
    }

    public void setFlatmate(Flatmate flatmate) {
        this.flatmate = flatmate;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public LocalDateTime getDoneAt() {
        return doneAt;
    }

    public void setDoneAt(LocalDateTime doneAt) {
        this.doneAt = doneAt;
    }

    public Household getHousehold() {
        return household;
    }

    public void setHousehold(Household household) {
        this.household = household;
    }
}
