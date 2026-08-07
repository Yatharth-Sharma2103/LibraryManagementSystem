package com.example.library.strategy.recommendation;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.enums.BookStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HistoryBasedRecommendationStrategy implements RecommendationStrategy {
    @Override
    public List<Book> recommend(String patronId, List<Loan> loans, List<Book> books, int limit) {
        Set<String> borrowedIsbns = loans.stream()
                .filter(loan -> loan.getPatronId().equals(patronId))
                .map(Loan::getIsbn)
                .collect(Collectors.toSet());

        Map<String, Long> authorFrequency = books.stream()
                .filter(book -> borrowedIsbns.contains(book.getIsbn()))
                .collect(Collectors.groupingBy(Book::getAuthor, Collectors.counting()));

        return books.stream()
                .filter(book -> !borrowedIsbns.contains(book.getIsbn()))
                .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                .sorted(Comparator.comparing((Book book) -> authorFrequency.getOrDefault(book.getAuthor(), 0L))
                        .reversed()
                        .thenComparing(Function.identity(), Comparator.comparing(Book::getTitle)))
                .limit(limit)
                .toList();
    }
}
