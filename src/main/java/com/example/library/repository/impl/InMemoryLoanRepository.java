package com.example.library.repository.impl;

import com.example.library.model.Loan;
import com.example.library.repository.LoanRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLoanRepository implements LoanRepository {
    private final Map<String, Loan> loans = new HashMap<>();

    @Override
    public void save(Loan loan) {
        loans.put(loan.getLoanId(), loan);
    }

    @Override
    public Optional<Loan> findById(String loanId) {
        return Optional.ofNullable(loans.get(loanId));
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    @Override
    public List<Loan> findByPatronId(String patronId) {
        return loans.values().stream()
                .filter(loan -> loan.getPatronId().equals(patronId))
                .toList();
    }

    @Override
    public Optional<Loan> findActiveLoan(String patronId, String isbn) {
        return loans.values().stream()
                .filter(loan -> loan.getPatronId().equals(patronId))
                .filter(loan -> loan.getIsbn().equals(isbn))
                .filter(Loan::isActive)
                .findFirst();
    }
}
