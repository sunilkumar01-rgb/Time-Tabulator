package com.Time.Tabulator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.TimeSlot;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Integer> {

}