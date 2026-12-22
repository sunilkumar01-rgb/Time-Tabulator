package com.Time.Tabulator.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Time.Tabulator.entity.TimeSlot;
import com.Time.Tabulator.service.TimeSlotService;

@Controller
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    public TimeSlotController(TimeSlotService timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping("/api/time-slots")
    @ResponseBody
    public List<TimeSlot> getAllTimeSlots() {
        return timeSlotService.getAllTimeSlots();
    }

    @PostMapping("/api/time-slots/save")
    @ResponseBody
    public String saveTimeSlot(
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam(required = false) String displayTime) {

        if (startTime == null || startTime.trim().isEmpty() ||
            endTime == null || endTime.trim().isEmpty()) {
            return "Start time and end time are required";
        }

        List<TimeSlot> all = timeSlotService.getAllTimeSlots();
        boolean exists = all.stream()
                .anyMatch(t -> t.getStartTime() != null &&
                              t.getEndTime() != null &&
                              t.getStartTime().equals(startTime.trim()) &&
                              t.getEndTime().equals(endTime.trim()));

        if (exists) {
            return "Time slot already exists";
        }

        Integer maxId = all.stream()
                .map(TimeSlot::getId)
                .filter(id -> id != null)
                .max(Integer::compareTo)
                .orElse(0);

        TimeSlot slot = new TimeSlot();
        slot.setId(maxId + 1);
        slot.setStartTime(startTime.trim());
        slot.setEndTime(endTime.trim());
        slot.setDisplayTime(displayTime != null && !displayTime.trim().isEmpty()
                ? displayTime.trim()
                : startTime.trim() + "-" + endTime.trim());

        timeSlotService.saveTimeSlot(slot);
        return "Time slot saved successfully";
    }
}