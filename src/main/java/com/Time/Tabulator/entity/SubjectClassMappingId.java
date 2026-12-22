package com.Time.Tabulator.entity;

import java.io.Serializable;
import java.util.Objects;

public class SubjectClassMappingId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer classId;
    private Integer subjectId;

    public SubjectClassMappingId() {}

    public SubjectClassMappingId(Integer classId, Integer subjectId) {
        this.classId = classId;
        this.subjectId = subjectId;
    }

    public Integer getClassId() { return classId; }
    public void setClassId(Integer classId) { this.classId = classId; }

    public Integer getSubjectId() { return subjectId; }
    public void setSubjectId(Integer subjectId) { this.subjectId = subjectId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubjectClassMappingId that = (SubjectClassMappingId) o;
        return Objects.equals(classId, that.classId) &&
               Objects.equals(subjectId, that.subjectId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(classId, subjectId);
    }
}