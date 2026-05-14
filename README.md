# Library Management System

A Java-based library management application built with Maven, demonstrating object-oriented design patterns, Java collections, exception handling, file I/O, recursion, and the Stream API.

---

## Features

| Feature | Details |
|---|---|
| **User types** | `Student` (≤5 books), `Teacher` (≤10 items), `Admin` (unlimited + reports) |
| **Item types** | `Book` (ISBN-13 validated), `DVD`, `Magazine` |
| **Multiple copies** | Items share content but have unique copy IDs |
| **Borrow / Return** | Full validation with domain-specific exceptions |
| **Search** | Recursive *and* Stream implementations; deduplicates copies |
| **Sorting** | Strategy pattern — sort items or users by multiple criteria |
| **Reports** | `Admin` implements `Reportable` — full, by-status, user reports |
| **CSV persistence** | Load on startup, admin backup at any time |
| **Java collections** | `List`, `Map`, `Stack`, `Queue`, `Set` all used in `Library` |

---

## Project Structure

```
src/
├── main/
│   ├── java/com/library/
│   │   ├── Main.java
│   │   ├── domain/          Item, Book, DVD, Magazine, User, Student, Teacher, Admin, Library, ItemStatus
│   │   ├── interfaces/      Reportable, SortStrategy<T>
│   │   ├── service/         BorrowingService, SearchService, CSVService, SortingService
│   │   │   └── sorting/     TitleAscStrategy, TitleDescStrategy, AuthorStrategy,
│   │   │                    StatusStrategy, UserNameStrategy, UserIdStrategy, BorrowedCountStrategy
│   │   ├── exception/       LibraryException (base) + 5 specific exceptions
│   │   └── util/            Constants, Validation
│   └── resources/
│       ├── books.csv        Initial items (books, DVDs, magazines)
│       └── users.csv        Initial users
└── test/
    └── java/com/library/
        ├── domain/          BookTest, UserTest
        └── service/         BorrowingServiceTest, SearchServiceTest, CSVServiceTest
```

---

## Quick Start

### Prerequisites
- IntelliJ IDEA
- JDK 25
- Maven 3.9+

### Run
```bash
mvn compile exec:java
```

### Test
```bash
mvn test
```

---

## CSV Format

### `books.csv` (all item types)
```
id,type,title,status,field1,field2,field3
I001,BOOK,The Great Gatsby,AVAILABLE,9780743273565,F. Scott Fitzgerald,Classic
I011,DVD,Inception,AVAILABLE,Christopher Nolan,148,
I016,MAGAZINE,National Geographic,AVAILABLE,101,National Geographic Society,
```

### `users.csv`
```
id,type,name,borrowedItemIds
U001,STUDENT,Alice Johnson,
U002,TEACHER,Bob Smith,I001;I003
U003,ADMIN,Carol Williams,
```

---

## Design Highlights

- **Strategy Pattern** — `SortStrategy<T>` lets callers swap sorting algorithms at runtime
- **Template Method** — `User` defines the contract; `Student`, `Teacher`, `Admin` implement `canBorrow()`
- **Singleton** — `Library.getInstance()` is the single source of truth
- **Recursive search** — `SearchService.searchByTitleRecursive()` uses a private recursive helper
- **Deduplication** — search results expose at most one copy per unique content key (ISBN, title+director, etc.)
- **Exception hierarchy** — `LibraryException` base class with six typed subclasses
