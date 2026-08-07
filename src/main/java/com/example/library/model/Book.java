package com.example.library.model;

import com.example.library.model.enums.BookStatus;

import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private final String isbn;
    private int publicationYear;
    private BookStatus status;
    private String branchId;

    public Book(String title, String author, String isbn, int publicationYear) {
        this(title, author, isbn, publicationYear, null);
    }

    public Book(String title, String author, String isbn, int publicationYear, String branchId) {
        this.title = requireNonBlank(title, "title");
        this.author = requireNonBlank(author, "author");
        this.isbn = requireNonBlank(isbn, "isbn");
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
        this.branchId = branchId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public String getBranchId() {
        return branchId;
    }

    public void updateDetails(String title, String author, int publicationYear) {
        this.title = requireNonBlank(title, "title");
        this.author = requireNonBlank(author, "author");
        this.publicationYear = publicationYear;
    }

    public void markStatus(BookStatus status) {
        this.status = Objects.requireNonNull(status, "status cannot be null");
    }

    public void assignBranch(String branchId) {
        this.branchId = branchId;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return isbn.equals(book.isbn);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publicationYear=" + publicationYear +
                ", status=" + status +
                '}';
    }
}
