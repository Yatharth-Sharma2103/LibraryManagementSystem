package com.example.library.model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final String loanId;
    private final String isbn;
    private final String patronId;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String loanId, String isbn, String patronId, LocalDate checkoutDate, LocalDate dueDate) {
        this.loanId = requireNonBlank(loanId, "loanId");
        this.isbn = requireNonBlank(isbn, "isbn");
        this.patronId = requireNonBlank(patronId, "patronId");
        this.checkoutDate = Objects.requireNonNull(checkoutDate, "checkoutDate cannot be null");
        this.dueDate = Objects.requireNonNull(dueDate, "dueDate cannot be null");
    }

    public String getLoanId() {
        return loanId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPatronId() {
        return patronId;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = Objects.requireNonNull(returnDate, "returnDate cannot be null");
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
