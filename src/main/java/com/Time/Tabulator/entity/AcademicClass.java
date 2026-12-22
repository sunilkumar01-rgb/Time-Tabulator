package com.Time.Tabulator.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "academic_classes")
public class AcademicClass {

    @Id
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    private Integer semester;

    private String section;

    @Column(name = "room_no")
    private String roomNo;

    public AcademicClass() {
    }

    public AcademicClass(Integer id, Branch branch, Integer semester,
                         String section, String roomNo) {
        this.id = id;
        this.branch = branch;
        this.semester = semester;
        this.section = section;
        this.roomNo = roomNo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }
}