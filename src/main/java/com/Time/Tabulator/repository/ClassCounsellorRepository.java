
package com.Time.Tabulator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Time.Tabulator.entity.ClassCounsellor;

public interface ClassCounsellorRepository
        extends JpaRepository<ClassCounsellor, Integer> {

    Optional<ClassCounsellor> findByAcademicClass_Id(Integer classId);

}