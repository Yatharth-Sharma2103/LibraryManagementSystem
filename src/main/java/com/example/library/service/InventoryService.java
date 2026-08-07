package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.enums.BookStatus;
import com.example.library.repository.BookRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InventoryService {
    private final BookRepository bookRepository;

    public InventoryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> listAvailableBooks() {
        return bookRepository.findAll().stream()
                .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                .toList();
    }

    public List<Book> listBorrowedBooks() {
        return bookRepository.findAll().stream()
                .filter(book -> book.getStatus() == BookStatus.BORROWED)
                .toList();
    }

    public Map<BookStatus, Long> countByStatus() {
        return bookRepository.findAll().stream()
                .collect(Collectors.groupingBy(Book::getStatus, Collectors.counting()));
    }
}
