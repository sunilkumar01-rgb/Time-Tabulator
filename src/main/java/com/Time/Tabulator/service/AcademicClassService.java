package com.Time.Tabulator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.repository.AcademicClassRepository;

@Service
public class AcademicClassService {

    private final AcademicClassRepository academicClassRepository;

    public AcademicClassService(
            AcademicClassRepository academicClassRepository) {

        this.academicClassRepository = academicClassRepository;
    }

    public List<AcademicClass> getAllAcademicClasses() {

        return academicClassRepository.findAll();
    }

    public List<AcademicClass> getAcademicClassesByBranchId(
            Integer branchId) {

        return academicClassRepository
                .findByBranchId(branchId);
    }

    public AcademicClass findClass(
            Integer branchId,
            Integer semester,
            String section) {

        return academicClassRepository
                .findByBranchIdAndSemesterAndSection(
                        branchId,
                        semester,
                        section
                );
    }

    public AcademicClass getAcademicClassById(
            Integer id) {

        return academicClassRepository
                .findById(id)
                .orElse(null);
    }

    public AcademicClass saveAcademicClass(
            AcademicClass academicClass) {

        return academicClassRepository.save(
                academicClass
        );
    }

    public void deleteAcademicClass(Integer id) {

        academicClassRepository.deleteById(id);
    }
}