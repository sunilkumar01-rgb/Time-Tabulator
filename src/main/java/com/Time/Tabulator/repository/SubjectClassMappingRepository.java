package com.Time.Tabulator.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.SubjectClassMapping;
import com.Time.Tabulator.entity.SubjectClassMappingId;

public interface SubjectClassMappingRepository
        extends JpaRepository<SubjectClassMapping, SubjectClassMappingId> {

    List<SubjectClassMapping> findByAcademicClass_Id(Integer classId);

    Optional<SubjectClassMapping> findByAcademicClass_IdAndSubject_Id(
            Integer classId,
            Integer subjectId
    );

    Optional<SubjectClassMapping> findByAcademicClass_IdAndSubject_IdAndFaculty_Id(
            Integer classId,
            Integer subjectId,
            Integer facultyId
    );
}