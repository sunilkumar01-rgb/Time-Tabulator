package com.Time.Tabulator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.AcademicClass;

public interface AcademicClassRepository
        extends JpaRepository<AcademicClass, Integer> {

    List<AcademicClass> findByBranchId(Integer branchId);

    AcademicClass findByBranchIdAndSemesterAndSection(
            Integer branchId,
            Integer semester,
            String section
    );
}