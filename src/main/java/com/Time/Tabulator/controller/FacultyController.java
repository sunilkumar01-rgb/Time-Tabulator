package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Faculty;
import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.service.AcademicClassService;
import com.Time.Tabulator.service.FacultyService;
import com.Time.Tabulator.service.TimetableEntryService;

@Controller
public class FacultyController {

    private final FacultyService facultyService;
    @SuppressWarnings("unused")
	private final AcademicClassService academicClassService;
    private final TimetableEntryService timetableEntryService;

    public FacultyController(
            FacultyService facultyService,
            AcademicClassService academicClassService,
            TimetableEntryService timetableEntryService) {

        this.facultyService = facultyService;
        this.academicClassService = academicClassService;
        this.timetableEntryService = timetableEntryService;
    }

    @GetMapping("/faculty")
    public String facultyPage(Model model) {
        List<Faculty> facultyList = facultyService.getAllFaculty();
        model.addAttribute("facultyList", facultyList);
        return "faculty";
    }

    @GetMapping("/faculty/timetable")
    public String facultyTimetable(
            @RequestParam Integer facultyId,
            Model model) {

        Faculty faculty = facultyService.getFacultyById(facultyId);

        if (faculty == null) {
            model.addAttribute("error", "Faculty not found.");
            return "faculty";
        }

        List<TimetableEntry> entries =
                timetableEntryService.getTimetableByFacultyId(facultyId);

        model.addAttribute("faculty", faculty);
        model.addAttribute("timetableEntries", entries);

        return "faculty";
    }

    @GetMapping("/api/faculty-list")
    @ResponseBody
    public List<Faculty> getFacultyListApi() {
        return facultyService.getAllFaculty();
    }

    @PostMapping("/api/faculty/save")
    @ResponseBody
    public String saveFaculty(
            @RequestParam String name,
            @RequestParam String code) {

        if (name == null || name.trim().isEmpty() ||
            code == null || code.trim().isEmpty()) {
            return "Name and code are required";
        }

        List<Faculty> all = facultyService.getAllFaculty();
        boolean codeExists = all.stream()
                .anyMatch(f -> f.getCode() != null &&
                              f.getCode().equalsIgnoreCase(code.trim()));

        if (codeExists) {
            return "Faculty code already exists";
        }

        Integer maxId = all.stream()
                .map(Faculty::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        Faculty faculty = new Faculty();
        faculty.setId(maxId + 1);
        faculty.setName(name.trim());
        faculty.setCode(code.trim().toUpperCase());

        facultyService.saveFaculty(faculty);
        return "Faculty saved successfully";
    }
}