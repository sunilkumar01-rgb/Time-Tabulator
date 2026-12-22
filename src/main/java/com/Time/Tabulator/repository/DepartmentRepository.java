package com.Time.Tabulator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

}