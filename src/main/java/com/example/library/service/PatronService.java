package com.example.library.service;

import com.example.library.exception.PatronNotFoundException;
import com.example.library.factory.PatronFactory;
import com.example.library.model.Loan;
import com.example.library.model.Patron;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.List;

public class PatronService {
    private static final Logger logger = LoggerFactory.getLogger(PatronService.class);

    private final PatronRepository patronRepository;
    private final LoanRepository loanRepository;
    private final PatronFactory patronFactory;

    public PatronService(PatronRepository patronRepository, LoanRepository loanRepository, PatronFactory patronFactory) {
        this.patronRepository = patronRepository;
        this.loanRepository = loanRepository;
        this.patronFactory = patronFactory;
    }

    public Patron addPatron(String patronId, String name, String email, String phone) {
        Patron patron = patronFactory.create(patronId, name, email, phone);
        patronRepository.save(patron);
        logger.info("Added patron {}", patronId);
        return patron;
    }

    public Patron updatePatron(String patronId, String name, String email, String phone) {
        Patron patron = getPatronById(patronId);
        patron.updateContact(name, email, phone);
        patronRepository.save(patron);
        logger.info("Updated patron {}", patronId);
        return patron;
    }

    public Patron getPatronById(String patronId) {
        return patronRepository.findById(patronId)
                .orElseThrow(() -> new PatronNotFoundException("Patron not found: " + patronId));
    }

    public List<Loan> getBorrowHistory(String patronId) {
        getPatronById(patronId);
        return loanRepository.findByPatronId(patronId).stream()
                .sorted(Comparator.comparing(Loan::getCheckoutDate).reversed())
                .toList();
    }
}
