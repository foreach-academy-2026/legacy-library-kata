package com.legacylibrary.repository;

import com.legacylibrary.domain.BookFactory;
import com.legacylibrary.domain.BookFormat;
import com.legacylibrary.domain.User;
import com.legacylibrary.domain.UserType;
import org.springframework.stereotype.Component;

@Component
public class SampleData {
    private final InMemoryBookRepository books;
    private final InMemoryUserRepository users;
    private final InMemoryLoanRepository loans;

    public SampleData(InMemoryBookRepository books, InMemoryUserRepository users, InMemoryLoanRepository loans) {
        this.books = books;
        this.users = users;
        this.loans = loans;
        reset();
    }

    public void reset() {
        books.clear();
        users.clear();
        loans.clear();

        users.save(new User("Alice", UserType.STUDENT));
        users.save(new User("Bob", UserType.TEACHER));

        books.save(BookFactory.create("Clean Code", "Robert C. Martin", "123-456", BookFormat.PAPER));
        books.save(BookFactory.create("Effective Java", "Joshua Bloch", "999-888", BookFormat.PDF));
    }
}
