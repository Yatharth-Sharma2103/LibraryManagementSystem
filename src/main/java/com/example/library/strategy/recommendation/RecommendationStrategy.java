package com.example.library.strategy.recommendation;

import com.example.library.model.Book;
import com.example.library.model.Loan;

import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(String patronId, List<Loan> loans, List<Book> books, int limit);
}
