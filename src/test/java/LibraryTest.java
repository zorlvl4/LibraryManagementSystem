
import org.example.domain.*;
import org.example.exceptions.LibraryOperationException;
import org.example.util.Constants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Student student;
    private Teacher teacher;
    private Admin admin;
    private Book javaBook;
    private Book pythonBook;
    private DVD inceptionDVD;

    @BeforeEach
    void setUp() {
        Library.items.clear();
        Library.users.clear();

        // Initialize Users
        student = new Student("S001", "Alice", new ArrayList<>());
        teacher = new Teacher("T001", "Bob", new ArrayList<>());
        admin = new Admin("A001", "Charlie");

        // Initialize Items
        javaBook = new Book("B001", "Java Programming", Item.Status.IN_STORE, "1234567890123", "John Smith", "Tech");
        pythonBook = new Book("B002", "Python Basics", Item.Status.IN_STORE, "9876543210987", "Jane Doe", "Tech");
        inceptionDVD = new DVD("D001", "Inception", Item.Status.IN_STORE, "Christopher Nolan", 148);

        Library.items.add(javaBook);
        Library.items.add(pythonBook);
        Library.items.add(inceptionDVD);
    }

    @Test
    @DisplayName("Should throw exception when Admin tries to borrow")
    void testAdminCannotBorrow() {
        assertThrows(LibraryOperationException.class, () -> Library.borrow(admin, javaBook));
    }

    @Test
    @DisplayName("Student should be limited to 5 books and NO other items")
    void testStudentBorrowingRules() throws LibraryOperationException {
        // Requirement: Students only borrow books
        assertThrows(LibraryOperationException.class, () -> Library.borrow(student, inceptionDVD));

        // Fill student quota
        for (int i = 0; i < Constants.MAX_BOOKS_STUDENT; i++) {
            Book b = new Book("TEST" + i, "Title", Item.Status.IN_STORE, "1234567890123", "Author", "Genre");
            Library.borrow(student, b);
        }

        // 6th book should fail
        Book extraBook = new Book("B999", "Extra", Item.Status.IN_STORE, "1234567890123", "A", "G");
        LibraryOperationException exception = assertThrows(LibraryOperationException.class, () -> Library.borrow(student, extraBook));
        assertTrue(exception.getMessage().contains("limit reached"));
    }

    @Test
    @DisplayName("Should throw exception if item is already borrowed")
    void testItemAvailability() throws LibraryOperationException {
        Library.borrow(teacher, javaBook);

        assertThrows(LibraryOperationException.class, () -> Library.borrow(student, javaBook));
    }

    @Test
    @DisplayName("Recursive search should find correct items")
    void testRecursiveSearch() {
        Map<Library.ItemType, Set<Item>> results = Library.recursiveSearch("Inception");
        assertTrue(results.get(Library.ItemType.DVD).contains(inceptionDVD));
    }

    @Test
    @DisplayName("Stream search should find items case-insensitively")
    void testStreamSearch() {
        Map<Library.ItemType, Set<Item>> results = Library.streamSearch("JAVA");
        assertTrue(results.get(Library.ItemType.BOOK).contains(javaBook));
    }

    @Test
    @DisplayName("Return item should update status and user list")
    void testReturnItem() throws LibraryOperationException {
        Library.borrow(teacher, pythonBook);
        assertEquals(Item.Status.BORROWED, pythonBook.getStatus());

        Library.returnItem(teacher, pythonBook);
        assertEquals(Item.Status.IN_STORE, pythonBook.getStatus());
        assertFalse(teacher.getBorrowedItems().contains(pythonBook));
    }
}