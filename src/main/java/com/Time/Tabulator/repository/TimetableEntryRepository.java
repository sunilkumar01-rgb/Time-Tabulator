package com.Time.Tabulator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.TimetableEntry;

public interface TimetableEntryRepository
        extends JpaRepository<TimetableEntry, Integer> {

    List<TimetableEntry> findByAcademicClass_Id(
            Integer classId
    );

    boolean existsByAcademicClass_IdAndDayAndTimeSlot_Id(
            Integer classId,
            String day,
            Integer timeSlotId
    );

    List<TimetableEntry> findByFaculty_Id(
            Integer facultyId
    );

    List<TimetableEntry> findByAcademicClass_IdAndIsPublished(
            Integer classId,
            boolean isPublished
    );

    List<TimetableEntry> findByFaculty_IdOrderByDayAscTimeSlot_IdAsc(
            Integer facultyId
    );

    List<TimetableEntry> findByAcademicClass_IdAndDayAndTimeSlot_Id(
            Integer classId,
            String day,
            Integer timeSlotId
    );

    List<TimetableEntry> findByFaculty_IdAndDayAndTimeSlot_Id(
            Integer facultyId,
            String day,
            Integer timeSlotId
    );

    List<TimetableEntry> findByAcademicClass_IdOrderByDayAscTimeSlot_IdAsc(
            Integer classId
    );
}