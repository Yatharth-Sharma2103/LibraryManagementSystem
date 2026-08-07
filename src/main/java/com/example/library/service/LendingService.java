package com.example.library.service;

import com.example.library.exception.BookUnavailableException;
import com.example.library.factory.LoanFactory;
import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.Reservation;
import com.example.library.model.enums.BookStatus;
import com.example.library.observer.BookAvailabilitySubject;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.PatronRepository;
import com.example.library.repository.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

public class LendingService {
    private static final Logger logger = LoggerFactory.getLogger(LendingService.class);

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final LoanRepository loanRepository;
    private final LoanFactory loanFactory;
    private final ReservationRepository reservationRepository;
    private final BookAvailabilitySubject notificationSubject;

    public LendingService(
            BookRepository bookRepository,
            PatronRepository patronRepository,
            LoanRepository loanRepository,
            LoanFactory loanFactory,
            ReservationRepository reservationRepository,
            BookAvailabilitySubject notificationSubject
    ) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.loanRepository = loanRepository;
        this.loanFactory = loanFactory;
        this.reservationRepository = reservationRepository;
        this.notificationSubject = notificationSubject;
    }

    public Loan checkoutBook(String patronId, String isbn) {
        patronRepository.findById(patronId)
                .orElseThrow(() -> new IllegalArgumentException("Patron not found: " + patronId));
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));

        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new BookUnavailableException("Book is not available for checkout: " + isbn);
        }

        Loan loan = loanFactory.create(isbn, patronId, LocalDate.now());
        loanRepository.save(loan);
        book.markStatus(BookStatus.BORROWED);
        bookRepository.save(book);
        logger.info("Book {} checked out by patron {}", isbn, patronId);
        return loan;
    }

    public void returnBook(String patronId, String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));
        Loan activeLoan = loanRepository.findActiveLoan(patronId, isbn)
                .orElseThrow(() -> new IllegalArgumentException("Active loan not found for patron and book"));

        activeLoan.markReturned(LocalDate.now());
        loanRepository.save(activeLoan);

        Reservation next = reservationRepository.popNextReservation(isbn).orElse(null);
        if (next != null) {
            book.markStatus(BookStatus.RESERVED);
            notificationSubject.notifyBookAvailable(next.getPatronId(), isbn);
        } else {
            book.markStatus(BookStatus.AVAILABLE);
        }
        bookRepository.save(book);
        logger.info("Book {} returned by patron {}", isbn, patronId);
    }
}
