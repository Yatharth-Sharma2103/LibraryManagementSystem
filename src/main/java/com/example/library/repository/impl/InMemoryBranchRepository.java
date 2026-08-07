package com.example.library.repository.impl;

import com.example.library.model.LibraryBranch;
import com.example.library.repository.BranchRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryBranchRepository implements BranchRepository {
    private final Map<String, LibraryBranch> branches = new HashMap<>();

    @Override
    public void save(LibraryBranch branch) {
        branches.put(branch.getBranchId(), branch);
    }

    @Override
    public Optional<LibraryBranch> findById(String branchId) {
        return Optional.ofNullable(branches.get(branchId));
    }

    @Override
    public List<LibraryBranch> findAll() {
        return new ArrayList<>(branches.values());
    }
}
