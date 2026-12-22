package com.Time.Tabulator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.Branch;
import com.Time.Tabulator.repository.BranchRepository;

@Service
public class BranchService {

    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    public List<Branch> getBranchesByCourseId(Integer courseId) {
        return branchRepository.findByCourseId(courseId);
    }

    public Branch getBranchById(Integer id) {
        return branchRepository.findById(id).orElse(null);
    }

    public Branch saveBranch(Branch branch) {
        return branchRepository.save(branch);
    }

    public void deleteBranch(Integer id) {
        branchRepository.deleteById(id);
    }
}