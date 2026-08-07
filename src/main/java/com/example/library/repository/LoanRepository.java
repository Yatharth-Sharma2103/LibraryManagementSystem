package com.example.library.repository;

import com.example.library.model.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    void save(Loan loan);

    Optional<Loan> findById(String loanId);

    List<Loan> findAll();

    List<Loan> findByPatronId(String patronId);

    Optional<Loan> findActiveLoan(String patronId, String isbn);
}
