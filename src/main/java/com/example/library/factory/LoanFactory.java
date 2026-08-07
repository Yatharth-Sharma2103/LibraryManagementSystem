package com.example.library.factory;

import com.example.library.model.Loan;
import com.example.library.util.IdGenerator;

import java.time.LocalDate;

public class LoanFactory {
    private final int defaultLoanDays;

    public LoanFactory() {
        this(14);
    }

    public LoanFactory(int defaultLoanDays) {
        this.defaultLoanDays = defaultLoanDays;
    }

    public Loan create(String isbn, String patronId, LocalDate checkoutDate) {
        return new Loan(
                IdGenerator.newId(),
                isbn,
                patronId,
                checkoutDate,
                checkoutDate.plusDays(defaultLoanDays)
        );
    }
}
