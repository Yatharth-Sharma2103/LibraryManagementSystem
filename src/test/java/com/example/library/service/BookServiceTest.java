package com.example.library.service;

import com.example.library.factory.BookFactory;
import com.example.library.repository.impl.InMemoryBookRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookServiceTest {
    @Test
    void addAndSearchBookByTitleWorks() {
        BookService service = new BookService(new InMemoryBookRepository(), new BookFactory());
        service.addBook("Clean Code", "Robert C. Martin", "ISBN-1", 2008);

        assertEquals(1, service.search("title", "clean").size());
    }
}
