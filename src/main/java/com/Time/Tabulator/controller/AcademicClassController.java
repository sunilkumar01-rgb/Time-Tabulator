package com.Time.Tabulator.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.entity.Branch;
import com.Time.Tabulator.service.AcademicClassService;
import com.Time.Tabulator.service.BranchService;

@Controller
public class AcademicClassController {

    private final AcademicClassService academicClassService;
    private final BranchService branchService;

    public AcademicClassController(
            AcademicClassService academicClassService,
            BranchService branchService) {
        this.academicClassService = academicClassService;
        this.branchService = branchService;
    }

    @GetMapping("/academic-classes")
    public String getAcademicClasses(Model model) {
        List<AcademicClass> academicClasses =
                academicClassService.getAllAcademicClasses();
        model.addAttribute("academicClasses", academicClasses);
        return "academic-classes";
    }

    @GetMapping("/api/academic-classes/branch/{branchId}")
    @ResponseBody
    public List<AcademicClass> getAcademicClassesByBranch(
            @PathVariable Integer branchId) {
        return academicClassService.getAcademicClassesByBranchId(branchId);
    }

    @GetMapping("/api/academic-classes/all")
    @ResponseBody
    public List<Map<String, Object>> getAllClassesDetailed() {
        List<AcademicClass> all = academicClassService.getAllAcademicClasses();
        List<Map<String, Object>> result = new ArrayList<>();

        for (AcademicClass ac : all) {
            if (ac.getBranch() == null ||
                ac.getBranch().getCourse() == null ||
                ac.getBranch().getCourse().getDepartment() == null) {
                continue;
            }

            Map<String, Object> map = new HashMap<>();
            map.put("classId", ac.getId());
            map.put("departmentName",
                    ac.getBranch().getCourse().getDepartment().getName());
            map.put("courseName",
                    ac.getBranch().getCourse().getName());
            map.put("branchName",
                    ac.getBranch().getName());
            map.put("semester", ac.getSemester());
            map.put("section", ac.getSection());
            result.add(map);
        }

        return result;
    }

    @PostMapping("/api/academic-classes/save")
    @ResponseBody
    public String saveAcademicClass(
            @RequestParam Integer branchId,
            @RequestParam Integer semester,
            @RequestParam String section,
            @RequestParam(required = false) String roomNo) {

        if (branchId == null || semester == null ||
            section == null || section.trim().isEmpty()) {
            return "Branch, semester and section are required";
        }

        Branch branch = branchService.getBranchById(branchId);
        if (branch == null) {
            return "Invalid branch";
        }

        List<AcademicClass> all = academicClassService.getAllAcademicClasses();
        boolean exists = all.stream()
                .anyMatch(a -> a.getBranch() != null &&
                              a.getBranch().getId().equals(branchId) &&
                              a.getSemester() != null &&
                              a.getSemester().equals(semester) &&
                              a.getSection() != null &&
                              a.getSection().equalsIgnoreCase(section.trim()));

        if (exists) {
            return "Class already exists for this branch + semester + section";
        }

        Integer maxId = all.stream()
                .map(AcademicClass::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        AcademicClass ac = new AcademicClass();
        ac.setId(maxId + 1);
        ac.setBranch(branch);
        ac.setSemester(semester);
        ac.setSection(section.trim().toUpperCase());
        ac.setRoomNo(roomNo != null ? roomNo.trim() : null);

        academicClassService.saveAcademicClass(ac);
        return "Class saved successfully";
    }
}