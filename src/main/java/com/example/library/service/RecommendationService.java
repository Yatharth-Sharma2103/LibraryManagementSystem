package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.strategy.recommendation.RecommendationStrategy;

import java.util.List;

public class RecommendationService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final RecommendationStrategy recommendationStrategy;

    public RecommendationService(
            LoanRepository loanRepository,
            BookRepository bookRepository,
            RecommendationStrategy recommendationStrategy
    ) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.recommendationStrategy = recommendationStrategy;
    }

    public List<Book> recommend(String patronId, int limit) {
        return recommendationStrategy.recommend(
                patronId,
                loanRepository.findAll(),
                bookRepository.findAll(),
                limit
        );
    }
}
