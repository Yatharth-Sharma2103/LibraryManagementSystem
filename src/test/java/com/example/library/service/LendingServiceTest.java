package com.example.library.service;

import com.example.library.factory.BookFactory;
import com.example.library.factory.LoanFactory;
import com.example.library.factory.PatronFactory;
import com.example.library.model.enums.BookStatus;
import com.example.library.observer.NotificationService;
import com.example.library.repository.impl.InMemoryBookRepository;
import com.example.library.repository.impl.InMemoryLoanRepository;
import com.example.library.repository.impl.InMemoryPatronRepository;
import com.example.library.repository.impl.InMemoryReservationRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LendingServiceTest {
    @Test
    void checkoutAndReturnUpdatesBookStatus() {
        InMemoryBookRepository bookRepository = new InMemoryBookRepository();
        InMemoryPatronRepository patronRepository = new InMemoryPatronRepository();
        InMemoryLoanRepository loanRepository = new InMemoryLoanRepository();
        InMemoryReservationRepository reservationRepository = new InMemoryReservationRepository();

        BookService bookService = new BookService(bookRepository, new BookFactory());
        PatronService patronService = new PatronService(patronRepository, loanRepository, new PatronFactory());
        LendingService lendingService = new LendingService(
                bookRepository, patronRepository, loanRepository, new LoanFactory(), reservationRepository, new NotificationService()
        );

        bookService.addBook("Refactoring", "Martin Fowler", "ISBN-2", 1999);
        patronService.addPatron("P2", "Sam", "sam@mail.com", "789");

        lendingService.checkoutBook("P2", "ISBN-2");
        assertEquals(BookStatus.BORROWED, bookService.getBookByIsbn("ISBN-2").getStatus());

        lendingService.returnBook("P2", "ISBN-2");
        assertEquals(BookStatus.AVAILABLE, bookService.getBookByIsbn("ISBN-2").getStatus());
    }
}
