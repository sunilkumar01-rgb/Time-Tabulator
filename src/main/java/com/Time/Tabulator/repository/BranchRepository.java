package com.Time.Tabulator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.Branch;

public interface BranchRepository extends JpaRepository<Branch, Integer> {

    List<Branch> findByCourseId(Integer courseId);

}