package com.example.library.strategy.search;

import com.example.library.model.Book;

import java.util.List;

public interface BookSearchStrategy {
    List<Book> search(String query, List<Book> books);
}
