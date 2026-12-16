package com.legacylibrary;

import com.legacylibrary.util.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculationTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("additionne deux nombres")
    void addsTwoNumbers() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    @DisplayName("soustrait deux nombres")
    void subtractsTwoNumbers() {
        assertEquals(6, calculator.sub(10, 4));
    }

    @Test
    @DisplayName("multiplie deux nombres")
    void multipliesTwoNumbers() {
        assertEquals(42, calculator.mul(6, 7));
    }

    @Test
    @DisplayName("divise deux nombres entiers, sans garder les décimales (7 / 2 = 3)")
    void dividesTwoNumbers() {
        assertEquals(3, calculator.div(7, 2));
    }

    @Test
    @DisplayName("refuse une division par zéro")
    void rejectsADivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.div(5, 0));
    }
}
