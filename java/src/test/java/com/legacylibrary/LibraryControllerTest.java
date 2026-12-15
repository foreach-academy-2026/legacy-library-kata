package com.legacylibrary;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Test d'origine du projet. Partie libre : que vérifie-t-il vraiment ?
public class LibraryControllerTest {


    @Test
    public void testCreateLoanAndList() {
        BookService bookService = new BookService(new InMemoryBookRepository());
        UserService userService = new UserService(new InMemoryUserRepository());
        LibraryController controller = new LibraryController(bookService, userService, new LoanService(bookService, userService, List.of()));

        Map<String, String> req = new HashMap<>();
        req.put("isbn", "123-456");
        req.put("userName", "Alice");

        Loan loan = controller.createLoan(req);
        Assertions.assertEquals("123-456", loan.getBook().getIsbn());
        Assertions.assertEquals("Alice", loan.getUser().getName());

        List<Loan> loans = controller.getUserLoans("Alice").getBody();
        Assertions.assertEquals(1, loans.size());
        Assertions.assertEquals("123-456", loans.get(0).getBook().getIsbn());
    }
}
