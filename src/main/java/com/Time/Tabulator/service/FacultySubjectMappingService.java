package com.Time.Tabulator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.FacultySubjectMapping;
import com.Time.Tabulator.repository.FacultySubjectMappingRepository;

@Service
public class FacultySubjectMappingService {

    private final FacultySubjectMappingRepository repository;

    public FacultySubjectMappingService(FacultySubjectMappingRepository repository) {
        this.repository = repository;
    }

    public FacultySubjectMapping createMapping(FacultySubjectMapping mapping) {

        boolean exists = repository.existsByFacultyIdAndSubjectIdAndAcademicClassId(
                mapping.getFacultyId(),
                mapping.getSubjectId(),
                mapping.getAcademicClassId()
        );

        if (exists) {
            throw new RuntimeException("This teacher-subject-section mapping already exists.");
        }

        return repository.save(mapping);
    }

    public List<Object[]> getAllMappings() {
        return repository.findAllMappings();
    }

    public List<Object[]> getMappingsByClassId(Integer classId) {
        return repository.findMappingsByClassId(classId);
    }

    public void deleteMapping(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Mapping not found.");
        }
        repository.deleteById(id);
    }
}