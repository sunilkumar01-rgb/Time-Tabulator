
package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.ClassCounsellor;
import com.Time.Tabulator.service.ClassCounsellorService;

@Controller
public class ClassCounsellorController {

    private final ClassCounsellorService classCounsellorService;

    public ClassCounsellorController(
            ClassCounsellorService classCounsellorService) {

        this.classCounsellorService = classCounsellorService;
    }

    @GetMapping("/class-counsellors")
    public String getClassCounsellors(Model model) {

        List<ClassCounsellor> counsellors =
                classCounsellorService.getAllClassCounsellors();

        model.addAttribute(
                "counsellors",
                counsellors
        );

        return "class-counsellors";
    }

    @GetMapping("/api/class-counsellor/class/{classId}")
    @ResponseBody
    public ClassCounsellor getClassCounsellorByClassId(
            @PathVariable Integer classId) {

        return classCounsellorService
                .getClassCounsellorByClassId(classId);
    }
}
