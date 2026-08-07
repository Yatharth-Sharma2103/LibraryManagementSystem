package com.example.library.repository;

import com.example.library.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void save(Book book);

    Optional<Book> findByIsbn(String isbn);

    List<Book> findAll();

    boolean deleteByIsbn(String isbn);
}
