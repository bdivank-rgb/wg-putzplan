package com.divank.wgputzplan.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
// One chore can only be planned once per week in a WG.
// The database refuses a second row, even if two requests arrive at the same moment.
@Table(uniqueConstraints = @UniqueConstraint(
        name = "uk_assignment_household_week_task",
        columnNames = {"household_id", "week_start", "task_id"}))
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

    private LocalDate weekStart;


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

    public LocalDate getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(LocalDate weekStart) {
        this.weekStart = weekStart;
    }
}
