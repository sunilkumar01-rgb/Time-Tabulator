package com.Time.Tabulator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.entity.Faculty;
import com.Time.Tabulator.entity.Subject;
import com.Time.Tabulator.entity.SubjectClassMapping;
import com.Time.Tabulator.entity.SubjectClassMappingId;
import com.Time.Tabulator.repository.SubjectClassMappingRepository;

@Service
public class SubjectClassMappingService {

    private final SubjectClassMappingRepository subjectClassMappingRepository;

    public SubjectClassMappingService(SubjectClassMappingRepository subjectClassMappingRepository) {
        this.subjectClassMappingRepository = subjectClassMappingRepository;
    }

    public List<SubjectClassMapping> getAllMappings() {
        return subjectClassMappingRepository.findAll();
    }

    public SubjectClassMapping getMappingById(SubjectClassMappingId id) {
        return subjectClassMappingRepository.findById(id).orElse(null);
    }

    public SubjectClassMapping saveMapping(SubjectClassMapping mapping) {
        return subjectClassMappingRepository.save(mapping);
    }

    public void deleteMapping(SubjectClassMappingId id) {
        subjectClassMappingRepository.deleteById(id);
    }

    public List<SubjectClassMapping> getMappingsByClassId(Integer classId) {
        return subjectClassMappingRepository.findByAcademicClass_Id(classId);
    }

    public void incrementLectures(AcademicClass academicClass, Subject subject, Faculty faculty) {
        if (academicClass == null || subject == null) return;

        Integer classId = academicClass.getId();
        Integer subjectId = subject.getId();
        Integer facultyId = faculty != null ? faculty.getId() : null;

        if (facultyId != null) {
            Optional<SubjectClassMapping> exact =
                    subjectClassMappingRepository.findByAcademicClass_IdAndSubject_IdAndFaculty_Id(
                            classId, subjectId, facultyId);
            if (exact.isPresent()) {
                SubjectClassMapping m = exact.get();
                Integer current = m.getLectures() != null ? m.getLectures() : 0;
                m.setLectures(current + 1);
                subjectClassMappingRepository.save(m);
                return;
            }
        }

        Optional<SubjectClassMapping> bySubject =
                subjectClassMappingRepository.findByAcademicClass_IdAndSubject_Id(
                        classId, subjectId);
        if (bySubject.isPresent()) {
            SubjectClassMapping m = bySubject.get();
            Integer current = m.getLectures() != null ? m.getLectures() : 0;
            m.setLectures(current + 1);
            subjectClassMappingRepository.save(m);
            return;
        }

        SubjectClassMapping mapping = new SubjectClassMapping(
                academicClass, subject, faculty, 1
        );
        subjectClassMappingRepository.save(mapping);
    }

    public void decrementLectures(AcademicClass academicClass, Subject subject, Faculty faculty) {
        if (academicClass == null || subject == null) return;

        Integer classId = academicClass.getId();
        Integer subjectId = subject.getId();
        Integer facultyId = faculty != null ? faculty.getId() : null;

        Optional<SubjectClassMapping> existing = Optional.empty();

        if (facultyId != null) {
            existing = subjectClassMappingRepository.findByAcademicClass_IdAndSubject_IdAndFaculty_Id(
                    classId, subjectId, facultyId);
        }

        if (!existing.isPresent()) {
            existing = subjectClassMappingRepository.findByAcademicClass_IdAndSubject_Id(
                    classId, subjectId);
        }

        if (existing.isPresent()) {
            SubjectClassMapping m = existing.get();
            Integer current = m.getLectures() != null ? m.getLectures() : 0;

            if (current <= 1) {
                // Agar last lecture hai → row delete karo
                subjectClassMappingRepository.delete(m);
            } else {
                m.setLectures(current - 1);
                subjectClassMappingRepository.save(m);
            }
        }
    }
}