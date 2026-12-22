package com.Time.Tabulator.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "timetable_entries")
public class TimetableEntry {

    @Id
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private AcademicClass academicClass;

    private String day;

    @ManyToOne
    @JoinColumn(name = "time_slot_id")
    private TimeSlot timeSlot;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty faculty;

    /*
     * false = Draft
     * true  = Applied / Published
     */
    private boolean isPublished = false;

    // 🆕 Lab ke liye: group code (G1 / G2)
    @Column(name = "group_code")
    private String groupCode;

    // 🆕 Lab ke liye: lab room (F-208, F-207, etc.)
    @Column(name = "lab_room")
    private String labRoom;

    public TimetableEntry() {
    }

    public TimetableEntry(
            Integer id,
            AcademicClass academicClass,
            String day,
            TimeSlot timeSlot,
            Subject subject,
            Faculty faculty) {

        this.id = id;
        this.academicClass = academicClass;
        this.day = day;
        this.timeSlot = timeSlot;
        this.subject = subject;
        this.faculty = faculty;
        this.isPublished = false;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public AcademicClass getAcademicClass() {
        return academicClass;
    }

    public void setAcademicClass(AcademicClass academicClass) {
        this.academicClass = academicClass;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public boolean isPublished() {
        return isPublished;
    }

    public void setPublished(boolean published) {
        isPublished = published;
    }

    // 🆕 Getters/Setters for groupCode
    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    // 🆕 Getters/Setters for labRoom
    public String getLabRoom() {
        return labRoom;
    }

    public void setLabRoom(String labRoom) {
        this.labRoom = labRoom;
    }
}