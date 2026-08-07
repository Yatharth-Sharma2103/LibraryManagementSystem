package com.example.library.service;

import com.example.library.factory.BookFactory;
import com.example.library.model.enums.BookStatus;
import com.example.library.repository.impl.InMemoryBookRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InventoryServiceTest {
    @Test
    void countByStatusIncludesAvailableBooks() {
        InMemoryBookRepository repository = new InMemoryBookRepository();
        BookService bookService = new BookService(repository, new BookFactory());
        InventoryService inventoryService = new InventoryService(repository);

        bookService.addBook("DDD", "Eric Evans", "ISBN-3", 2003);
        bookService.addBook("Effective Java", "Joshua Bloch", "ISBN-4", 2018);

        assertEquals(2L, inventoryService.countByStatus().get(BookStatus.AVAILABLE));
    }
}
