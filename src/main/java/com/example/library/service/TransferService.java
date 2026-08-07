package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.enums.BookStatus;
import com.example.library.repository.BookRepository;

public class TransferService {
    private final BookRepository bookRepository;
    private final BranchService branchService;

    public TransferService(BookRepository bookRepository, BranchService branchService) {
        this.bookRepository = bookRepository;
        this.branchService = branchService;
    }

    public void transferBook(String isbn, String fromBranchId, String toBranchId) {
        branchService.getBranchById(fromBranchId);
        branchService.getBranchById(toBranchId);

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));

        if (book.getStatus() == BookStatus.BORROWED) {
            throw new IllegalStateException("Cannot transfer borrowed book");
        }
        if (!fromBranchId.equals(book.getBranchId())) {
            throw new IllegalArgumentException("Book is not at source branch");
        }
        book.assignBranch(toBranchId);
        bookRepository.save(book);
    }
}
