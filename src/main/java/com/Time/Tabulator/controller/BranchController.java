package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Branch;
import com.Time.Tabulator.entity.Course;
import com.Time.Tabulator.service.BranchService;
import com.Time.Tabulator.service.CourseService;

@Controller
public class BranchController {

    private final BranchService branchService;
    private final CourseService courseService;

    public BranchController(BranchService branchService,
                            CourseService courseService) {
        this.branchService = branchService;
        this.courseService = courseService;
    }

    @GetMapping("/branches")
    public String getBranches(Model model) {
        List<Branch> branches = branchService.getAllBranches();
        model.addAttribute("branches", branches);
        return "branches";
    }

    @GetMapping("/api/branches/course/{courseId}")
    @ResponseBody
    public List<Branch> getBranchesByCourse(
            @PathVariable Integer courseId) {
        return branchService.getBranchesByCourseId(courseId);
    }

    @PostMapping("/api/branches/save")
    @ResponseBody
    public String saveBranch(
            @RequestParam String name,
            @RequestParam Integer courseId) {

        if (name == null || name.trim().isEmpty() || courseId == null) {
            return "Name and course are required";
        }

        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            return "Invalid course";
        }

        List<Branch> all = branchService.getAllBranches();
        boolean nameExists = all.stream()
                .anyMatch(b -> b.getName() != null &&
                              b.getName().equalsIgnoreCase(name.trim()));

        if (nameExists) {
            return "Branch name already exists";
        }

        Integer maxId = all.stream()
                .map(Branch::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        Branch branch = new Branch();
        branch.setId(maxId + 1);
        branch.setName(name.trim());
        branch.setCourse(course);

        branchService.saveBranch(branch);
        return "Branch saved successfully";
    }
}