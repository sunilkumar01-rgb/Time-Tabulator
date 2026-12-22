package com.Time.Tabulator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByDepartmentId(Integer departmentId);

}