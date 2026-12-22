package com.Time.Tabulator.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.service.AcademicClassService;
import com.Time.Tabulator.service.DepartmentService;
import com.Time.Tabulator.service.TimetableEntryService;

@Controller
public class FacultyTimetableController {

    private static final Logger logger = LoggerFactory.getLogger(FacultyTimetableController.class);

    private final DepartmentService departmentService;
    private final AcademicClassService academicClassService;
    private final TimetableEntryService timetableEntryService;

    public FacultyTimetableController(
            DepartmentService departmentService,
            AcademicClassService academicClassService,
            TimetableEntryService timetableEntryService) {
        this.departmentService = departmentService;
        this.academicClassService = academicClassService;
        this.timetableEntryService = timetableEntryService;
    }

    @GetMapping("/faculty-timetable")
    public String facultyTimetablePage(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "faculty-timetable";
    }

    @GetMapping("/api/faculty/timetable")
    @ResponseBody
    public List<TimetableEntry> getFacultyTimetable(
            @RequestParam Integer branchId,
            @RequestParam Integer semester,
            @RequestParam String section) {

        logger.info("=== FACULTY TIMETABLE API CALLED ===");
        logger.info("branchId: {}, semester: {}, section: {}", branchId, semester, section);

        try {
            AcademicClass academicClass = academicClassService.findClass(branchId, semester, section);
            logger.info("AcademicClass found: {}", academicClass);

            if (academicClass == null) {
                logger.warn("AcademicClass NOT found!");
                return List.of();
            }

            logger.info("Fetching published timetable for classId: {}", academicClass.getId());
            List<TimetableEntry> entries = timetableEntryService.getPublishedTimetableByClassId(academicClass.getId());
            logger.info("Found {} entries", entries.size());

            return entries;

        } catch (Exception e) {
            logger.error("ERROR in FacultyTimetableController: ", e);
            throw new RuntimeException("Error loading timetable: " + e.getMessage(), e);
        }
    }
}