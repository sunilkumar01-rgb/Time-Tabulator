package com.Time.Tabulator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.TimeSlot;
import com.Time.Tabulator.repository.TimeSlotRepository;

@Service
public class TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;

    public TimeSlotService(TimeSlotRepository timeSlotRepository) {
        this.timeSlotRepository = timeSlotRepository;
    }

    public List<TimeSlot> getAllTimeSlots() {
        return timeSlotRepository.findAll();
    }

    public TimeSlot getTimeSlotById(Integer id) {
        return timeSlotRepository.findById(id).orElse(null);
    }

    public TimeSlot saveTimeSlot(TimeSlot timeSlot) {
        return timeSlotRepository.save(timeSlot);
    }

    public void deleteTimeSlot(Integer id) {
        timeSlotRepository.deleteById(id);
    }
}