package com.example.library.service;

import com.example.library.factory.PatronFactory;
import com.example.library.repository.impl.InMemoryLoanRepository;
import com.example.library.repository.impl.InMemoryPatronRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PatronServiceTest {
    @Test
    void addAndUpdatePatronWorks() {
        PatronService service = new PatronService(
                new InMemoryPatronRepository(),
                new InMemoryLoanRepository(),
                new PatronFactory()
        );
        service.addPatron("P1", "Alex", "alex@mail.com", "123");
        service.updatePatron("P1", "Alex K", "alexk@mail.com", "456");

        assertEquals("Alex K", service.getPatronById("P1").getName());
    }
}
