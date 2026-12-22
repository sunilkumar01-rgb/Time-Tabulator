package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Course;
import com.Time.Tabulator.entity.Department;
import com.Time.Tabulator.service.CourseService;
import com.Time.Tabulator.service.DepartmentService;

@Controller
public class CourseController {

    private final CourseService courseService;
    private final DepartmentService departmentService;

    public CourseController(CourseService courseService,
                            DepartmentService departmentService) {
        this.courseService = courseService;
        this.departmentService = departmentService;
    }

    @GetMapping("/courses")
    public String getCourses(Model model) {
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        return "courses";
    }

    @GetMapping("/api/courses/department/{departmentId}")
    @ResponseBody
    public List<Course> getCoursesByDepartment(
            @PathVariable Integer departmentId) {
        return courseService.getCoursesByDepartmentId(departmentId);
    }

    @PostMapping("/api/courses/save")
    @ResponseBody
    public String saveCourse(
            @RequestParam String name,
            @RequestParam String code,
            @RequestParam Integer departmentId) {

        if (name == null || name.trim().isEmpty() ||
            code == null || code.trim().isEmpty() ||
            departmentId == null) {
            return "Name, code and department are required";
        }

        Department department = departmentService.getDepartmentById(departmentId);
        if (department == null) {
            return "Invalid department";
        }

        List<Course> all = courseService.getAllCourses();
        boolean codeExists = all.stream()
                .anyMatch(c -> c.getCode() != null &&
                              c.getCode().equalsIgnoreCase(code.trim()));

        if (codeExists) {
            return "Course code already exists";
        }

        Integer maxId = all.stream()
                .map(Course::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        Course course = new Course();
        course.setId(maxId + 1);
        course.setName(name.trim());
        course.setCode(code.trim().toUpperCase());
        course.setDepartment(department);

        courseService.saveCourse(course);
        return "Course saved successfully";
    }
}