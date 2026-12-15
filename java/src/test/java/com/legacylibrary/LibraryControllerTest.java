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

        LoanResponse loan = controller.createLoan(req).getBody();
        Assertions.assertEquals("123-456", loan.book().isbn());
        Assertions.assertEquals("Alice", loan.user().name());

        List<LoanResponse> loans = controller.getUserLoans("Alice").getBody();
        Assertions.assertEquals(1, loans.size());
        Assertions.assertEquals("123-456", loans.get(0).book().isbn());
    }
}
