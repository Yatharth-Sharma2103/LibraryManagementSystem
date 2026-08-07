package com.example.library.repository;

import com.example.library.model.LibraryBranch;

import java.util.List;
import java.util.Optional;

public interface BranchRepository {
    void save(LibraryBranch branch);

    Optional<LibraryBranch> findById(String branchId);

    List<LibraryBranch> findAll();
}
