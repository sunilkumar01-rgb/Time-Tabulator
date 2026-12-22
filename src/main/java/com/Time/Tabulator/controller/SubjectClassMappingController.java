package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.Time.Tabulator.entity.SubjectClassMapping;
import com.Time.Tabulator.service.SubjectClassMappingService;

@RestController
public class SubjectClassMappingController {

    private final SubjectClassMappingService subjectClassMappingService;

    public SubjectClassMappingController(SubjectClassMappingService subjectClassMappingService) {
        this.subjectClassMappingService = subjectClassMappingService;
    }

    @GetMapping("/api/subject-class-mappings/class/{classId}")
    @ResponseBody
    public List<SubjectClassMapping> getSubjectClassMappingsByClassId(@PathVariable Integer classId) {
        return subjectClassMappingService.getMappingsByClassId(classId);
    }
}