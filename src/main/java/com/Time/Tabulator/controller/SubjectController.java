package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Subject;
import com.Time.Tabulator.service.SubjectService;

@Controller
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping("/subjects")
    public String getSubjects(Model model) {
        List<Subject> subjects = subjectService.getAllSubjects();
        model.addAttribute("subjects", subjects);
        return "subjects";
    }

    @GetMapping("/api/subjects")
    @ResponseBody
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @PostMapping("/api/subjects/save")
    @ResponseBody
    public String saveSubject(
            @RequestParam String code,
            @RequestParam String name,
            @RequestParam(required = false) String universityCode,
            @RequestParam(required = false) String color) {

        if (code == null || code.trim().isEmpty() ||
            name == null || name.trim().isEmpty()) {
            return "Code and name are required";
        }

        List<Subject> all = subjectService.getAllSubjects();
        boolean codeExists = all.stream()
                .anyMatch(s -> s.getCode() != null &&
                              s.getCode().equalsIgnoreCase(code.trim()));

        if (codeExists) {
            return "Subject code already exists";
        }

        Integer maxId = all.stream()
                .map(Subject::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        Subject subject = new Subject();
        subject.setId(maxId + 1);
        subject.setCode(code.trim().toUpperCase());
        subject.setName(name.trim());
        subject.setUniversityCode(universityCode != null ? universityCode.trim() : null);
        subject.setColor(color != null && !color.trim().isEmpty() ? color.trim() : "#F5F5F5");

        subjectService.saveSubject(subject);
        return "Subject saved successfully";
    }
}