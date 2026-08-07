package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Reservation;
import com.example.library.model.enums.BookStatus;
import com.example.library.repository.BookRepository;
import com.example.library.repository.PatronRepository;
import com.example.library.repository.ReservationRepository;
import com.example.library.util.IdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

public class ReservationService {
    private static final Logger logger = LoggerFactory.getLogger(ReservationService.class);

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final ReservationRepository reservationRepository;

    public ReservationService(
            BookRepository bookRepository,
            PatronRepository patronRepository,
            ReservationRepository reservationRepository
    ) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.reservationRepository = reservationRepository;
    }

    public Reservation reserveBook(String patronId, String isbn) {
        patronRepository.findById(patronId)
                .orElseThrow(() -> new IllegalArgumentException("Patron not found: " + patronId));
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));
        if (book.getStatus() == BookStatus.AVAILABLE) {
            throw new IllegalStateException("Book is available; checkout directly");
        }
        Reservation reservation = new Reservation(IdGenerator.newId(), isbn, patronId, LocalDateTime.now());
        reservationRepository.save(reservation);
        logger.info("Patron {} reserved book {}", patronId, isbn);
        return reservation;
    }

    public List<Reservation> getReservationsByIsbn(String isbn) {
        return reservationRepository.findByIsbn(isbn);
    }
}
