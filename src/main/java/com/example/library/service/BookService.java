package com.example.library.service;

import com.example.library.exception.BookNotFoundException;
import com.example.library.exception.DuplicateIsbnException;
import com.example.library.factory.BookFactory;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import com.example.library.strategy.search.AuthorSearchStrategy;
import com.example.library.strategy.search.BookSearchStrategy;
import com.example.library.strategy.search.IsbnSearchStrategy;
import com.example.library.strategy.search.TitleSearchStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

public class BookService {
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;
    private final BookFactory bookFactory;
    private final Map<String, BookSearchStrategy> searchStrategies;

    public BookService(BookRepository bookRepository, BookFactory bookFactory) {
        this.bookRepository = bookRepository;
        this.bookFactory = bookFactory;
        this.searchStrategies = Map.of(
                "title", new TitleSearchStrategy(),
                "author", new AuthorSearchStrategy(),
                "isbn", new IsbnSearchStrategy()
        );
    }

    public Book addBook(String title, String author, String isbn, int publicationYear) {
        if (bookRepository.findByIsbn(isbn).isPresent()) {
            throw new DuplicateIsbnException("Book already exists with ISBN: " + isbn);
        }
        Book book = bookFactory.create(title, author, isbn, publicationYear);
        bookRepository.save(book);
        logger.info("Added book with ISBN {}", isbn);
        return book;
    }

    public void removeBook(String isbn) {
        if (!bookRepository.deleteByIsbn(isbn)) {
            throw new BookNotFoundException("Book not found for ISBN: " + isbn);
        }
        logger.info("Removed book with ISBN {}", isbn);
    }

    public Book updateBook(String isbn, String title, String author, int publicationYear) {
        Book book = getBookByIsbn(isbn);
        book.updateDetails(title, author, publicationYear);
        bookRepository.save(book);
        logger.info("Updated book with ISBN {}", isbn);
        return book;
    }

    public Book getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found for ISBN: " + isbn));
    }

    public List<Book> search(String mode, String query) {
        BookSearchStrategy strategy = searchStrategies.get(mode.toLowerCase());
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported search mode: " + mode);
        }
        return strategy.search(query, bookRepository.findAll());
    }

    public List<Book> listAll() {
        return bookRepository.findAll();
    }
}
