package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Time.Tabulator.entity.Faculty;
import com.Time.Tabulator.entity.FacultySubjectMapping;
import com.Time.Tabulator.entity.Subject;
import com.Time.Tabulator.repository.FacultyRepository;
import com.Time.Tabulator.repository.SubjectRepository;
import com.Time.Tabulator.service.FacultySubjectMappingService;

@RestController
@RequestMapping("/api/faculty-subject")
@CrossOrigin
public class FacultySubjectMappingController {

    private final FacultySubjectMappingService mappingService;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;

    public FacultySubjectMappingController(
            FacultySubjectMappingService mappingService,
            FacultyRepository facultyRepository,
            SubjectRepository subjectRepository) {
        this.mappingService = mappingService;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
    }

    @GetMapping("/faculties")
    public ResponseEntity<List<Faculty>> getAllFaculties() {
        return ResponseEntity.ok(facultyRepository.findAll());
    }

    @GetMapping("/teachers")
    public ResponseEntity<List<Faculty>> getAllTeachers(
            @RequestParam(required = false) Integer classId) {
        return ResponseEntity.ok(facultyRepository.findAll());
    }

    @GetMapping("/subjects")
    public ResponseEntity<List<Subject>> getAllSubjects(
            @RequestParam(required = false) Integer facultyId,
            @RequestParam(required = false) Integer classId) {
        return ResponseEntity.ok(subjectRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<?> createMapping(@RequestBody FacultySubjectMapping mapping) {
        try {
            FacultySubjectMapping saved = mappingService.createMapping(mapping);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

    @GetMapping("/mappings")
    public ResponseEntity<List<Object[]>> getAllMappings() {
        return ResponseEntity.ok(mappingService.getAllMappings());
    }

    @GetMapping("/mappings/class")
    public ResponseEntity<List<Object[]>> getMappingsByClass(
            @RequestParam Integer classId) {
        return ResponseEntity.ok(mappingService.getMappingsByClassId(classId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMapping(@PathVariable Integer id) {
        try {
            mappingService.deleteMapping(id);
            return ResponseEntity.ok("Mapping deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}