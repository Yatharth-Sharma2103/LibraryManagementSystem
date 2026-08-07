# Library Management System (Java)

A console-based Library Management System built in Java to demonstrate OOP, SOLID principles, and design patterns.

## Features

### Core Features
- Book management: add, update, remove, and search books by title, author, or ISBN.
- Patron management: add/update patrons and view borrowing history.
- Lending workflow: checkout and return books.
- Inventory management: view available/borrowed books and status counts.

### Optional Extensions Included
- Multi-branch support with branch creation and book transfer.
- Reservation system with queue behavior for unavailable books.
- Notification flow when reserved books become available.
- Recommendation system based on patron borrowing history.

## OOP and Design Principles

- **Encapsulation** through controlled updates in model classes.
- **Abstraction** via repository and service interfaces.
- **Polymorphism** via strategy interfaces and implementations.
- **SOLID** layering with clear separation of model, repository, and service logic.

## Design Patterns Used

1. **Strategy Pattern**
   - `BookSearchStrategy` with `TitleSearchStrategy`, `AuthorSearchStrategy`, and `IsbnSearchStrategy`.
   - `RecommendationStrategy` with `HistoryBasedRecommendationStrategy`.

2. **Factory Pattern**
   - `BookFactory`, `PatronFactory`, and `LoanFactory` for controlled object creation.

3. **Observer Pattern**
   - `NotificationService` (subject) and `PatronNotificationObserver` (observer) for reservation notifications.

## Project Structure

```text
src/main/java/com/example/library
├── app/             # CLI entry point
├── model/           # Domain entities and enums
├── repository/      # Repository interfaces + in-memory implementations
├── service/         # Business logic
├── strategy/        # Search and recommendation strategies
├── factory/         # Object creation factories
├── observer/        # Notification observer flow
├── exception/       # Custom exceptions
└── util/            # Utilities
```

## Class Diagram

```mermaid
classDiagram
    class Book {
        -String title
        -String author
        -String isbn
        -int publicationYear
        -BookStatus status
        -String branchId
    }
    class Patron {
        -String patronId
        -String name
        -String email
        -String phone
    }
    class Loan {
        -String loanId
        -String isbn
        -String patronId
        -LocalDate checkoutDate
        -LocalDate dueDate
        -LocalDate returnDate
    }
    class Reservation {
        -String reservationId
        -String isbn
        -String patronId
        -LocalDateTime reservedAt
    }
    class LibraryBranch {
        -String branchId
        -String name
        -String location
    }

    class BookService
    class PatronService
    class LendingService
    class InventoryService
    class BranchService
    class TransferService
    class ReservationService
    class RecommendationService

    class BookRepository
    class PatronRepository
    class LoanRepository
    class ReservationRepository
    class BranchRepository

    class BookSearchStrategy
    class RecommendationStrategy
    class NotificationService
    class BookAvailabilityObserver

    BookService --> BookRepository
    PatronService --> PatronRepository
    PatronService --> LoanRepository
    LendingService --> BookRepository
    LendingService --> PatronRepository
    LendingService --> LoanRepository
    LendingService --> ReservationRepository
    LendingService --> NotificationService
    InventoryService --> BookRepository
    BranchService --> BranchRepository
    TransferService --> BookRepository
    TransferService --> BranchService
    ReservationService --> BookRepository
    ReservationService --> PatronRepository
    ReservationService --> ReservationRepository
    RecommendationService --> LoanRepository
    RecommendationService --> BookRepository
    RecommendationService --> RecommendationStrategy

    BookService --> BookSearchStrategy
    NotificationService --> BookAvailabilityObserver
    Loan --> Book
    Loan --> Patron
    Reservation --> Book
    Reservation --> Patron
    Book --> LibraryBranch
```

## Submission Deliverables Checklist

- Java source code for the Library Management System.
- Clear and concise `README.md`.
- Class diagram included in this README.
- GitHub repository link: [LibraryManagementSystem](https://github.com/Yatharth-Sharma2103/LibraryManagementSystem).
- Submission PR link: [PR #1](https://github.com/Yatharth-Sharma2103/LibraryManagementSystem/pull/1).
- Repository visibility: Public.

## Tech Stack

- Java 21
- Maven
- SLF4J + Logback (logging)
- JUnit 5 (tests)

## How to Run

1. Clone the repository.
2. Open terminal in project root.
3. Run:

```bash
mvn compile
```

4. Start the application:

```bash
mvn exec:java -Dexec.mainClass="com.example.library.app.LibraryApplication"
```

If `exec:java` is not configured in your environment, run directly from your IDE by executing:
- `com.example.library.app.LibraryApplication`

## How to Test

```bash
mvn test
```

## Sample CLI Flow

1. Add a book.
2. Add a patron.
3. Checkout the book.
4. Return the book.
5. View inventory status.
6. Try reservation/recommendation/branch transfer options.

## Notes

- This project uses **in-memory storage only** (no database).
- It is intended as a learning-focused implementation for OOP and design patterns.
