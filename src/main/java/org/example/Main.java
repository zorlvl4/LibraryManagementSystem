package org.example;

import org.example.domain.*;
import org.example.exceptions.LibraryOperationException;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class Main {
    static void main() {
        System.out.println("Library Manange System");

        try {
            //1. Load data from CSVs
            System.out.println("\n[1] Initializing Data...");
            Library.load();
            System.out.println("Data initialized");

            //2. Setup demo
            if (Library.users.isEmpty()) {
                System.out.println("Library users are empty");
                Library.users.add(new Student("23", "Gregory", new ArrayList<>()));
                Library.users.add(new Teacher("24", "David", new ArrayList<>()));
                Library.users.add(new Admin("67", "System Admin"));
            }

            //3. Demonstration of borrowing
            User student = Library.users.stream().filter(u -> u instanceof Student).findFirst().get();
            Book javaBook = new Book("Java Mastery", "9780134685991", "Joshua Bloch", "Tech");
            Library.items.add(javaBook);

            System.out.println("\n[2] Testing Borrowing Logic...");
            try {
                System.out.println("Student " + student.getName() + " is borrowing: " + javaBook.getTitle());
                Library.borrow(student, javaBook);
                System.out.println("Item Status: " + javaBook.getStatus());

                // Intentional Fail: Try to borrow it again
                System.out.println("Attempting to borrow the same item again...");
                Library.borrow(student, javaBook);
            } catch (LibraryOperationException e) {
                System.out.println("Caught Expected Error: " + e.getMessage());
            }

            //4. Demonstration of stream and recursive search
            System.out.println("\n[3] Testing Borrowing Logic...");

            System.out.println("Stream search results");
            Map<Library.ItemType, Set<Item>> streamResults = Library.streamSearch("Java");
            for (Map.Entry<Library.ItemType, Set<Item>> entry : streamResults.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            System.out.println("Recursive Search results");
            Map<Library.ItemType, Set<Item>> recursiveResults = Library.recursiveSearch("Java");
            for (Map.Entry<Library.ItemType, Set<Item>> entry : recursiveResults.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }

            // 5. Generating Admin report
            System.out.println("Generating Admin Report...");
            Admin admin = null;
            for (User user : Library.users) {
                if (user instanceof Admin) {
                    admin = (Admin) user;
                    break;
                }
            }
            if (admin != null) {
                System.out.println(admin.reportAllItemsByStatusSections());
            }

            //6. Backup current state to CSV
            System.out.println("Backing up data to CSV file....");
            Library.export();
            System.out.println("Export Complete, system shutting down");

        } catch (Exception e) {
            System.out.println("critical system error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
