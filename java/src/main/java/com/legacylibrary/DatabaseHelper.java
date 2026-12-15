package com.legacylibrary;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    public static List<Book> books = new ArrayList<>();
    public static List<User> users = new ArrayList<>();
    public static List<Loan> loans = new ArrayList<>();

    static {
        seed();
    }

    // Remet la « base de données » dans son état de départ (utilisé par les tests)
    public static void reset() {
        books.clear();
        users.clear();
        loans.clear();
        seed();
    }

    private static void seed() {
        users.add(new User("Alice", "STUDENT"));
        users.add(new User("Bob", "TEACHER"));
        books.add(new Book("123-456", "Clean Code", "Robert C. Martin"));
        books.add(new EBook("999-888", "Effective Java", "Joshua Bloch", "PDF"));
    }
}
