package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.entity.Course;
import com.Time.Tabulator.entity.Department;
import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.service.AcademicClassService;
import com.Time.Tabulator.service.CourseService;
import com.Time.Tabulator.service.DepartmentService;
import com.Time.Tabulator.service.TimetableEntryService;

@Controller
public class TimetableController {

    private final DepartmentService departmentService;
    private final CourseService courseService;
    private final AcademicClassService academicClassService;
    private final TimetableEntryService timetableEntryService;

    public TimetableController(
            DepartmentService departmentService,
            CourseService courseService,
            AcademicClassService academicClassService,
            TimetableEntryService timetableEntryService) {

        this.departmentService = departmentService;
        this.courseService = courseService;
        this.academicClassService = academicClassService;
        this.timetableEntryService = timetableEntryService;
    }

    @GetMapping("/timetable")
    public String timetablePage(Model model) {

        List<Department> departments = departmentService.getAllDepartments();
        List<Course> courses = courseService.getAllCourses();

        model.addAttribute("departments", departments);
        model.addAttribute("courses", courses);

        return "timetable";
    }

    @GetMapping("/api/timetable")
    @ResponseBody
    public List<TimetableEntry> getTimetable(
            @RequestParam Integer branchId,
            @RequestParam Integer semester,
            @RequestParam String section) {

        System.out.println("=== TIMETABLE API CALLED ===");
        System.out.println("branchId: " + branchId);
        System.out.println("semester: " + semester);
        System.out.println("section: " + section);

        try {
            AcademicClass academicClass = academicClassService.findClass(branchId, semester, section);

            if (academicClass == null) {
                System.out.println("AcademicClass NOT found!");
                return List.of();
            }

            System.out.println("AcademicClass found: " + academicClass.getId());
            List<TimetableEntry> entries = timetableEntryService.getTimetableByClassId(academicClass.getId());
            System.out.println("Entries found: " + entries.size());

            return entries;

        } catch (Exception e) {
            System.out.println("ERROR in getTimetable: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error loading timetable: " + e.getMessage(), e);
        }
    }

    @PostMapping("/api/timetable/apply-all")
    @ResponseBody
    public String applyAll(
            @RequestParam Integer branchId,
            @RequestParam Integer semester,
            @RequestParam String section) {

        System.out.println("=== APPLY ALL CALLED ===");
        System.out.println("branchId: " + branchId);
        System.out.println("semester: " + semester);
        System.out.println("section: " + section);

        try {
            AcademicClass academicClass = academicClassService.findClass(branchId, semester, section);

            if (academicClass == null) {
                return "Class not found!";
            }

            timetableEntryService.publishTimetableByClassId(academicClass.getId());
            return "Timetable applied successfully!";

        } catch (Exception e) {
            System.out.println("ERROR in applyAll: " + e.getMessage());
            e.printStackTrace();
            return "Error applying timetable: " + e.getMessage();
        }
    }
}