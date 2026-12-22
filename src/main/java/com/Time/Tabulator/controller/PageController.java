package com.Time.Tabulator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.Time.Tabulator.entity.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        String role = user.getRole() == null ? "" : user.getRole().toUpperCase();

        switch (role) {
            case "STUDENT": return "redirect:/student-dashboard";
            case "CC":
            case "COORDINATOR": return "redirect:/coordinator-dashboard";
            case "DR": return "redirect:/director";
            case "FACULTY": return "redirect:/faculty-interface";
            case "HR": return "redirect:/hr";
            case "TIMETABLE":
            case "TIMETABLE COMMITTEE": return "redirect:/timetablecommittee";
            case "HOD": return "redirect:/hod";
            default:
                session.invalidate();
                return "redirect:/login";
        }
    }

    @GetMapping("/student-dashboard")
    public String studentDashboard(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "student-dashboard";
    }

    @GetMapping("/coordinator-dashboard")
    public String coordinatorDashboard(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "coordinator-dashboard";
    }

    @GetMapping("/director")
    public String directorPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "director";
    }

    @GetMapping("/faculty-interface")
    public String facultyInterfacePage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "faculty-interface";
    }

    @GetMapping("/hr")
    public String hrPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "hr";
    }

    @GetMapping("/timetablecommittee")
    public String timetableCommitteePage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "timetablecommittee";
    }

    @GetMapping("/hod")
    public String hodPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "hod";
    }

    @GetMapping("/table")
    public String tablePage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "table";
    }

    @GetMapping("/faculty-subject-map")
    public String facultySubjectMapPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "faculty-subject-map";
    }

    // /timetable, /faculty-timetable, /timetable-entry, /timetable-entries 
    // in sabke apne controllers hain, isliye yahan add NAHI karna hai.
}