
package com.Time.Tabulator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.ClassCounsellor;
import com.Time.Tabulator.repository.ClassCounsellorRepository;

@Service
public class ClassCounsellorService {

    private final ClassCounsellorRepository classCounsellorRepository;

    public ClassCounsellorService(
            ClassCounsellorRepository classCounsellorRepository) {

        this.classCounsellorRepository = classCounsellorRepository;
    }

    public List<ClassCounsellor> getAllClassCounsellors() {

        return classCounsellorRepository.findAll();
    }

    public ClassCounsellor getClassCounsellorById(Integer id) {

        return classCounsellorRepository
                .findById(id)
                .orElse(null);
    }

    public ClassCounsellor getClassCounsellorByClassId(
            Integer classId) {

        return classCounsellorRepository
                .findByAcademicClass_Id(classId)
                .orElse(null);
    }

    public ClassCounsellor saveClassCounsellor(
            ClassCounsellor classCounsellor) {

        return classCounsellorRepository.save(
                classCounsellor
        );
    }

    public void deleteClassCounsellor(Integer id) {

        classCounsellorRepository.deleteById(id);
    }
}