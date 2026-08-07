package com.example.library.service;

import com.example.library.model.LibraryBranch;
import com.example.library.repository.BranchRepository;

import java.util.List;

public class BranchService {
    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public void addBranch(String branchId, String name, String location) {
        branchRepository.save(new LibraryBranch(branchId, name, location));
    }

    public LibraryBranch getBranchById(String branchId) {
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new IllegalArgumentException("Branch not found: " + branchId));
    }

    public List<LibraryBranch> listBranches() {
        return branchRepository.findAll();
    }
}
