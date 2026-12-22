package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.AcademicClass;
import com.Time.Tabulator.entity.Faculty;
import com.Time.Tabulator.entity.Subject;
import com.Time.Tabulator.entity.TimeSlot;
import com.Time.Tabulator.entity.TimetableEntry;
import com.Time.Tabulator.service.AcademicClassService;
import com.Time.Tabulator.service.FacultyService;
import com.Time.Tabulator.service.SubjectService;
import com.Time.Tabulator.service.TimeSlotService;
import com.Time.Tabulator.service.TimetableEntryService;

@Controller
public class TimetableEntryController {

    private final TimetableEntryService timetableEntryService;
    private final AcademicClassService academicClassService;
    private final TimeSlotService timeSlotService;
    private final SubjectService subjectService;
    private final FacultyService facultyService;

    public TimetableEntryController(
            TimetableEntryService timetableEntryService,
            AcademicClassService academicClassService,
            TimeSlotService timeSlotService,
            SubjectService subjectService,
            FacultyService facultyService) {

        this.timetableEntryService = timetableEntryService;
        this.academicClassService = academicClassService;
        this.timeSlotService = timeSlotService;
        this.subjectService = subjectService;
        this.facultyService = facultyService;
    }

    @GetMapping("/timetable-entries")
    public String getTimetableEntries(Model model) {
        List<TimetableEntry> timetableEntries = timetableEntryService.getAllTimetableEntries();
        model.addAttribute("timetableEntries", timetableEntries);
        return "timetable-entries";
    }

    @GetMapping("/timetable-entry")
    public String timetableEntryPage(Model model) {
        return "timetable-entry";
    }

    @GetMapping("/api/timetable/all/{classId}")
    @ResponseBody
    public List<TimetableEntry> getAllEntriesForClass(@PathVariable Integer classId) {
        return timetableEntryService.getEntriesByClassId(classId);
    }

    @GetMapping("/api/timetable/entry/{id}")
    @ResponseBody
    public TimetableEntry getEntryById(@PathVariable Integer id) {
        return timetableEntryService.getTimetableEntryById(id);
    }

    @PostMapping("/api/timetable/save-v2")
    @ResponseBody
    public String saveEntryV2(
            @RequestParam Integer classId,
            @RequestParam String day,
            @RequestParam Integer timeSlotId,
            @RequestParam Integer subjectId,
            @RequestParam(required = false) Integer facultyId,
            @RequestParam(required = false) String groupCode,
            @RequestParam(required = false) String labRoom) {

        AcademicClass academicClass = academicClassService.getAcademicClassById(classId);
        TimeSlot timeSlot = timeSlotService.getTimeSlotById(timeSlotId);
        Subject subject = subjectService.getSubjectById(subjectId);
        Faculty faculty = (facultyId != null) ? facultyService.getFacultyById(facultyId) : null;

        if (academicClass == null || timeSlot == null || subject == null) {
            return "Invalid timetable data";
        }

        TimetableEntry entry = new TimetableEntry();
        entry.setAcademicClass(academicClass);
        entry.setDay(day);
        entry.setTimeSlot(timeSlot);
        entry.setSubject(subject);
        entry.setFaculty(faculty);
        entry.setGroupCode(groupCode);
        entry.setLabRoom(labRoom);

        return timetableEntryService.saveEntryWithValidation(entry);
    }

    @PutMapping("/api/timetable/update/{id}")
    @ResponseBody
    public String updateEntry(
            @PathVariable Integer id,
            @RequestParam Integer classId,
            @RequestParam String day,
            @RequestParam Integer timeSlotId,
            @RequestParam Integer subjectId,
            @RequestParam(required = false) Integer facultyId,
            @RequestParam(required = false) String groupCode,
            @RequestParam(required = false) String labRoom) {

        AcademicClass academicClass = academicClassService.getAcademicClassById(classId);
        TimeSlot timeSlot = timeSlotService.getTimeSlotById(timeSlotId);
        Subject subject = subjectService.getSubjectById(subjectId);
        Faculty faculty = (facultyId != null) ? facultyService.getFacultyById(facultyId) : null;

        if (academicClass == null || timeSlot == null || subject == null) {
            return "Invalid timetable data";
        }

        TimetableEntry entry = new TimetableEntry();
        entry.setAcademicClass(academicClass);
        entry.setDay(day);
        entry.setTimeSlot(timeSlot);
        entry.setSubject(subject);
        entry.setFaculty(faculty);
        entry.setGroupCode(groupCode);
        entry.setLabRoom(labRoom);

        return timetableEntryService.updateEntryWithValidation(id, entry);
    }

    @DeleteMapping("/api/timetable/delete/{id}")
    @ResponseBody
    public String deleteEntry(@PathVariable Integer id) {
        timetableEntryService.deleteTimetableEntry(id);
        return "Entry deleted successfully";
    }

    @PostMapping("/api/timetable/save")
    @ResponseBody
    public TimetableEntry saveTimetableEntry(
            @RequestParam Integer classId,
            @RequestParam String day,
            @RequestParam Integer timeSlotId,
            @RequestParam Integer subjectId,
            @RequestParam Integer facultyId) {

        AcademicClass academicClass = academicClassService.getAcademicClassById(classId);
        TimeSlot timeSlot = timeSlotService.getTimeSlotById(timeSlotId);
        Subject subject = subjectService.getSubjectById(subjectId);
        Faculty faculty = facultyService.getFacultyById(facultyId);

        if (academicClass == null || timeSlot == null || subject == null || faculty == null) {
            throw new IllegalArgumentException("Invalid timetable data");
        }

        TimetableEntry entry = new TimetableEntry();
        entry.setAcademicClass(academicClass);
        entry.setDay(day);
        entry.setTimeSlot(timeSlot);
        entry.setSubject(subject);
        entry.setFaculty(faculty);

        return timetableEntryService.saveTimetableEntry(entry);
    }
}