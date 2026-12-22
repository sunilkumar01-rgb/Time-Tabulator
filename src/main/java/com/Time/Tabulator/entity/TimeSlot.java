package com.Time.Tabulator.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "time_slots")
public class TimeSlot {

    @Id
    private Integer id;

    private String startTime;

    private String endTime;

    private String displayTime;

    public TimeSlot() {
    }

    public TimeSlot(Integer id, String startTime, String endTime, String displayTime) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.displayTime = displayTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getDisplayTime() {
        return displayTime;
    }

    public void setDisplayTime(String displayTime) {
        this.displayTime = displayTime;
    }
}