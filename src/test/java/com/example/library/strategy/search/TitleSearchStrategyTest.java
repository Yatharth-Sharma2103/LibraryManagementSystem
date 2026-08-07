package com.example.library.strategy.search;

import com.example.library.model.Book;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TitleSearchStrategyTest {
    @Test
    void searchMatchesByTitleCaseInsensitive() {
        TitleSearchStrategy strategy = new TitleSearchStrategy();
        List<Book> books = List.of(
                new Book("Head First Java", "Kathy Sierra", "ISBN-10", 2003),
                new Book("Java Concurrency in Practice", "Brian Goetz", "ISBN-11", 2006)
        );

        assertEquals(2, strategy.search("java", books).size());
    }
}
