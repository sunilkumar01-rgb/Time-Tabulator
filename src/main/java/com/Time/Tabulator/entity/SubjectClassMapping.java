package com.Time.Tabulator.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "subject_class_mappings")
public class SubjectClassMapping {

    @EmbeddedId
    private SubjectClassMappingId id;

    @ManyToOne
    @MapsId("classId")
    @JoinColumn(name = "class_id")
    private AcademicClass academicClass;

    @ManyToOne
    @MapsId("subjectId")
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty faculty;

    private Integer lectures;

    public SubjectClassMapping() {}

    public SubjectClassMapping(AcademicClass academicClass, Subject subject, Faculty faculty, Integer lectures) {
        this.academicClass = academicClass;
        this.subject = subject;
        this.faculty = faculty;
        this.lectures = lectures;
        this.id = new SubjectClassMappingId(academicClass.getId(), subject.getId());
    }

    public SubjectClassMappingId getId() { return id; }
    public void setId(SubjectClassMappingId id) { this.id = id; }

    public AcademicClass getAcademicClass() { return academicClass; }
    public void setAcademicClass(AcademicClass academicClass) { this.academicClass = academicClass; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Faculty getFaculty() { return faculty; }
    public void setFaculty(Faculty faculty) { this.faculty = faculty; }

    public Integer getLectures() { return lectures; }
    public void setLectures(Integer lectures) { this.lectures = lectures; }
}