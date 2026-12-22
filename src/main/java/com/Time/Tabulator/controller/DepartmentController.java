package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.Department;
import com.Time.Tabulator.service.DepartmentService;

@Controller
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/departments")
    public String getDepartments(Model model) {
        List<Department> departments = departmentService.getAllDepartments();
        model.addAttribute("departments", departments);
        return "departments";
    }

    @GetMapping("/api/departments")
    @ResponseBody
    public List<Department> getAllDepartmentsApi() {
        return departmentService.getAllDepartments();
    }

    @PostMapping("/api/departments/save")
    @ResponseBody
    public String saveDepartment(
            @RequestParam String name,
            @RequestParam String code) {

        if (name == null || name.trim().isEmpty() ||
            code == null || code.trim().isEmpty()) {
            return "Name and code are required";
        }

        List<Department> all = departmentService.getAllDepartments();
        boolean codeExists = all.stream()
                .anyMatch(d -> d.getCode() != null &&
                              d.getCode().equalsIgnoreCase(code.trim()));

        if (codeExists) {
            return "Department code already exists";
        }

        Integer maxId = all.stream()
                .map(Department::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        Department dept = new Department();
        dept.setId(maxId + 1);
        dept.setName(name.trim());
        dept.setCode(code.trim().toUpperCase());

        departmentService.saveDepartment(dept);
        return "Department saved successfully";
    }
}