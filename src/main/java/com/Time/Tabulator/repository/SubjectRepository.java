package com.Time.Tabulator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {

}