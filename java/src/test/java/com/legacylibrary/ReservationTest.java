package com.legacylibrary;

import com.legacylibrary.service.ReservationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReservationTest {

    private final TestLibrary library = new TestLibrary();
    private final ReservationService reservationService = library.reservationService;

    @Test
    @DisplayName("on peut réserver un livre emprunté par quelqu'un d'autre")
    void canReserveABookBorrowedBySomeoneElse() {
        library.loanService.createLoan("123-456", "Bob");

        assertTrue(reservationService.reserve("123-456", "Alice"));
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre disponible")
    void cannotReserveAnAvailableBook() {
        assertFalse(reservationService.reserve("123-456", "Alice"));
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre inconnu")
    void cannotReserveAnUnknownBook() {
        assertFalse(reservationService.reserve("000-000", "Alice"));
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre qu'on a soi-même emprunté")
    void cannotReserveABookYouBorrowedYourself() {
        library.loanService.createLoan("123-456", "Alice");

        assertFalse(reservationService.reserve("123-456", "Alice"));
    }

    @Test
    @DisplayName("on ne peut pas réserver un livre numérique")
    void cannotReserveAnEBook() {
        assertFalse(reservationService.reserve("999-888", "Alice"));
    }
}
