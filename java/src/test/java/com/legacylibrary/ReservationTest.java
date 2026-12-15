package com.legacylibrary;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Étape 5 · Réserver un livre avec reserve.
 */
class ReservationTest {

    private final BookRepository books = new InMemoryBookRepository();
    private final UserRepository users = new InMemoryUserRepository();
    private final TestData testData = new TestData(books, users);
    private final BookService bookService = new BookService(books);
    private final UserService userService = new UserService(users);
    private final LoanService loanService = new LoanService(bookService, userService, List.of());
    private final ReservationService reservationService = new ReservationService(bookService, userService);


    @Test
    @DisplayName("on peut réserver un livre emprunté par quelqu'un d'autre")
    void canReserveABookBorrowedBySomeoneElse() {
        // Arrange : Bob emprunte « Clean Code »
        loanService.createLoan("123-456", "Bob");

        // Act : Alice le réserve
        boolean reserved = reservationService.reserve("123-456", "Alice");

        // Assert
        assertTrue(reserved);
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre disponible")
    void cannotReserveAnAvailableBook() {
        // Arrange : « Clean Code » est disponible

        // Act
        boolean reserved = reservationService.reserve("123-456", "Alice");

        // Assert
        assertFalse(reserved);
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre inconnu")
    void cannotReserveAnUnknownBook() {
        // Arrange : aucun livre n'a l'ISBN 000-000

        // Act
        boolean reserved = reservationService.reserve("000-000", "Alice");

        // Assert
        assertFalse(reserved);
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre qu'on a soi-même emprunté")
    void cannotReserveABookYouBorrowedYourself() {
        // Arrange : Alice emprunte « Clean Code »
        loanService.createLoan("123-456", "Alice");

        // Act
        boolean reserved = reservationService.reserve("123-456", "Alice");

        // Assert
        assertFalse(reserved);
    }
}
