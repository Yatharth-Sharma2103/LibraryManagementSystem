package com.example.library.app;

import com.example.library.factory.BookFactory;
import com.example.library.factory.LoanFactory;
import com.example.library.factory.PatronFactory;
import com.example.library.model.Book;
import com.example.library.observer.NotificationService;
import com.example.library.observer.PatronNotificationObserver;
import com.example.library.repository.impl.InMemoryBookRepository;
import com.example.library.repository.impl.InMemoryBranchRepository;
import com.example.library.repository.impl.InMemoryLoanRepository;
import com.example.library.repository.impl.InMemoryPatronRepository;
import com.example.library.repository.impl.InMemoryReservationRepository;
import com.example.library.service.BookService;
import com.example.library.service.BranchService;
import com.example.library.service.InventoryService;
import com.example.library.service.LendingService;
import com.example.library.service.PatronService;
import com.example.library.service.RecommendationService;
import com.example.library.service.ReservationService;
import com.example.library.service.TransferService;
import com.example.library.strategy.recommendation.HistoryBasedRecommendationStrategy;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class qLibraryApplication {
    public static void main(String[] args) {
        InMemoryBookRepository bookRepository = new InMemoryBookRepository();
        InMemoryPatronRepository patronRepository = new InMemoryPatronRepository();
        InMemoryLoanRepository loanRepository = new InMemoryLoanRepository();
        InMemoryReservationRepository reservationRepository = new InMemoryReservationRepository();
        InMemoryBranchRepository branchRepository = new InMemoryBranchRepository();

        NotificationService notificationService = new NotificationService();
        notificationService.addObserver(new PatronNotificationObserver());

        BookService bookService = new BookService(bookRepository, new BookFactory());
        PatronService patronService = new PatronService(patronRepository, loanRepository, new PatronFactory());
        LendingService lendingService = new LendingService(
                bookRepository,
                patronRepository,
                loanRepository,
                new LoanFactory(),
                reservationRepository,
                notificationService
        );
        InventoryService inventoryService = new InventoryService(bookRepository);
        BranchService branchService = new BranchService(branchRepository);
        TransferService transferService = new TransferService(bookRepository, branchService);
        ReservationService reservationService = new ReservationService(bookRepository, patronRepository, reservationRepository);
        RecommendationService recommendationService = new RecommendationService(
                loanRepository, bookRepository, new HistoryBasedRecommendationStrategy()
        );

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String option = scanner.nextLine().trim();
            try {
                switch (option) {
                    case "1" -> addBook(scanner, bookService);
                    case "2" -> searchBooks(scanner, bookService);
                    case "3" -> addPatron(scanner, patronService);
                    case "4" -> checkoutBook(scanner, lendingService);
                    case "5" -> returnBook(scanner, lendingService);
                    case "6" -> showInventory(inventoryService);
                    case "7" -> reserveBook(scanner, reservationService);
                    case "8" -> recommendBooks(scanner, recommendationService);
                    case "9" -> addBranch(scanner, branchService);
                    case "10" -> transferBook(scanner, transferService);
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Add Book");
        System.out.println("2. Search Books");
        System.out.println("3. Add Patron");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. View Inventory");
        System.out.println("7. Reserve Book");
        System.out.println("8. Recommend Books");
        System.out.println("9. Add Branch");
        System.out.println("10. Transfer Book");
        System.out.println("0. Exit");
    }

    private static void addBook(Scanner scanner, BookService bookService) {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Publication Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        bookService.addBook(title, author, isbn, year);
        System.out.println("Book added.");
    }

    private static void searchBooks(Scanner scanner, BookService bookService) {
        System.out.print("Mode (title/author/isbn): ");
        String mode = scanner.nextLine();
        System.out.print("Query: ");
        String query = scanner.nextLine();
        List<Book> results = bookService.search(mode, query);
        results.forEach(System.out::println);
        if (results.isEmpty()) {
            System.out.println("No books found.");
        }
    }

    private static void addPatron(Scanner scanner, PatronService patronService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        patronService.addPatron(patronId, name, email, phone);
        System.out.println("Patron added.");
    }

    private static void checkoutBook(Scanner scanner, LendingService lendingService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        lendingService.checkoutBook(patronId, isbn);
        System.out.println("Book checked out.");
    }

    private static void returnBook(Scanner scanner, LendingService lendingService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        lendingService.returnBook(patronId, isbn);
        System.out.println("Book returned.");
    }

    private static void showInventory(InventoryService inventoryService) {
        List<Book> available = inventoryService.listAvailableBooks();
        List<Book> borrowed = inventoryService.listBorrowedBooks();
        Map<?, ?> count = inventoryService.countByStatus();
        System.out.println("Available: " + available.size());
        System.out.println("Borrowed: " + borrowed.size());
        System.out.println("Status counts: " + count);
    }

    private static void reserveBook(Scanner scanner, ReservationService reservationService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        reservationService.reserveBook(patronId, isbn);
        System.out.println("Reservation created.");
    }

    private static void recommendBooks(Scanner scanner, RecommendationService recommendationService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        List<Book> books = recommendationService.recommend(patronId, 5);
        books.forEach(System.out::println);
    }

    private static void addBranch(Scanner scanner, BranchService branchService) {
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Location: ");
        String location = scanner.nextLine();
        branchService.addBranch(branchId, name, location);
        System.out.println("Branch added.");
    }

    private static void transferBook(Scanner scanner, TransferService transferService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("From Branch ID: ");
        String fromBranchId = scanner.nextLine();
        System.out.print("To Branch ID: ");
        String toBranchId = scanner.nextLine();
        transferService.transferBook(isbn, fromBranchId, toBranchId);
        System.out.println("Transfer complete.");
    }
}
