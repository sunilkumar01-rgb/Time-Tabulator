package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Faculty;
import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.service.FacultyService;
import com.Time.Tabulator.service.TimetableEntryService;

@Controller
public class PersonalFacultyTimetableController {

    private final FacultyService facultyService;
    private final TimetableEntryService timetableEntryService;

    public PersonalFacultyTimetableController(
            FacultyService facultyService,
            TimetableEntryService timetableEntryService) {
        this.facultyService = facultyService;
        this.timetableEntryService = timetableEntryService;
    }

    // ============================================
    // PAGE: /facultytimetable
    // ============================================
    @GetMapping("/facultytimetable")
    public String facultyTimetablePage(
            @RequestParam(required = false) Integer facultyId,
            Model model) {

        model.addAttribute("facultyList", facultyService.getAllFaculty());

        if (facultyId != null) {
            Faculty faculty = facultyService.getFacultyById(facultyId);
            model.addAttribute("selectedFaculty", faculty);
            model.addAttribute("selectedFacultyId", facultyId);
        }

        return "personal-faculty-timetable";
    }

    // ============================================
    // API: /api/faculty/personal/timetable?facultyId=2
    // ============================================
    @GetMapping("/api/faculty/personal/timetable")
    @ResponseBody
    public List<TimetableEntry> getPersonalTimetable(
            @RequestParam Integer facultyId) {
        return timetableEntryService.getPersonalFacultyTimetable(facultyId);
    }
}