package com.example.library.strategy.search;

import com.example.library.model.Book;

import java.util.List;

public class TitleSearchStrategy implements BookSearchStrategy {
    @Override
    public List<Book> search(String query, List<Book> books) {
        String normalized = query.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(normalized))
                .toList();
    }
}
