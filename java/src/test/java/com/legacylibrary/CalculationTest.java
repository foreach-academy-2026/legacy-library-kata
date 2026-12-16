package com.legacylibrary;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Étape 1 · Échauffement : les calculs de LibraryManager.
 * Des fonctions simples : on leur donne des nombres, elles renvoient un résultat.
 */
class CalculationTest {

    private final LibraryManager manager = new LibraryManager();

    @Test
    @DisplayName("additionne deux nombres")
    void addsTwoNumbers() {
        // Arrange
        int a = 2;
        int b = 3;

        // Act
        int result = manager.add(a, b);

        // Assert
        assertEquals(5, result);
    }

    @Test
    @DisplayName("soustrait deux nombres")
    void subtractsTwoNumbers() {
        // Arrange
        int a = 5;
        int b = 3;

        // Act
        int result = manager.sub(a, b);

        // Assert
        assertEquals(2, result);    
    }

    @Test
    @DisplayName("multiplie deux nombres")
    void multipliesTwoNumbers() {
        // Arrange
        int a = 2;
        int b = 3;

        // Act
        int result = manager.mul(a, b);

        // Assert
        assertEquals(6, result);
    }

    @Test
    @DisplayName("divise deux nombres entiers, sans garder les décimales (7 / 2 = 3)")
    void dividesTwoNumbers() {
        // Arrange
        int a = 7;
        int b = 2;

        // Act
        int result = manager.div(a, b);

        // Assert
        assertEquals(3, result);
    }

    @Test
    @DisplayName("refuse une division par zéro")
    void rejectsADivisionByZero() {
        // Arrange
        int a = 7;
        int b = 0;

        // Act + Assert
        assertThrows(RuntimeException.class, () -> manager.div(a, b));
    }
}