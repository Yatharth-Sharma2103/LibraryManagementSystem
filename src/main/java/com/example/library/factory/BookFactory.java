package com.example.library.factory;

import com.example.library.model.Book;

public class BookFactory {
    public Book create(String title, String author, String isbn, int publicationYear) {
        return new Book(title, author, isbn, publicationYear);
    }
}
