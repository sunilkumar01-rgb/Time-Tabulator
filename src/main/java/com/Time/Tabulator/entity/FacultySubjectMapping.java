package com.Time.Tabulator.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "faculty_subject_mapping",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_faculty_subject_class",
            columnNames = {
                "faculty_id",
                "subject_id",
                "academic_class_id"
            }
        )
    }
)
public class FacultySubjectMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "faculty_id", nullable = false)
    private Integer facultyId;

    @Column(name = "subject_id", nullable = false)
    private Integer subjectId;

    @Column(name = "academic_class_id", nullable = false)
    private Integer academicClassId;

    public FacultySubjectMapping() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Integer facultyId) {
        this.facultyId = facultyId;
    }

    public Integer getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Integer subjectId) {
        this.subjectId = subjectId;
    }

    public Integer getAcademicClassId() {
        return academicClassId;
    }

    public void setAcademicClassId(Integer academicClassId) {
        this.academicClassId = academicClassId;
    }
}