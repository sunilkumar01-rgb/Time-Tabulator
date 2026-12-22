package com.Time.Tabulator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Time.Tabulator.entity.FacultySubjectMapping;

public interface FacultySubjectMappingRepository
        extends JpaRepository<FacultySubjectMapping, Integer> {

    boolean existsByFacultyIdAndSubjectIdAndAcademicClassId(
            Integer facultyId,
            Integer subjectId,
            Integer academicClassId
    );

    @Query("""
        SELECT
            fsm.id,
            f.id,
            f.name,
            f.code,
            s.id,
            s.name,
            s.code,
            ac.id,
            ac.semester,
            ac.section
        FROM FacultySubjectMapping fsm
        JOIN Faculty f ON f.id = fsm.facultyId
        JOIN Subject s ON s.id = fsm.subjectId
        JOIN AcademicClass ac ON ac.id = fsm.academicClassId
        ORDER BY f.name
    """)
    List<Object[]> findAllMappings();

    @Query("""
        SELECT
            fsm.id,
            f.id,
            f.name,
            f.code,
            s.id,
            s.name,
            s.code,
            ac.id,
            ac.semester,
            ac.section
        FROM FacultySubjectMapping fsm
        JOIN Faculty f ON f.id = fsm.facultyId
        JOIN Subject s ON s.id = fsm.subjectId
        JOIN AcademicClass ac ON ac.id = fsm.academicClassId
        WHERE ac.id = :classId
        ORDER BY f.name
    """)
    List<Object[]> findMappingsByClassId(@Param("classId") Integer classId);
}