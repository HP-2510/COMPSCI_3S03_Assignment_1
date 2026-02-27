package com.example.shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class DiscountServiceTest {

    private static final double EPS = 1e-12;
    private final DiscountService discountService = new DiscountService();

    @Test
    void applyDiscount_nullCode_returnsSubtotal() {
        assertEquals(100.0, discountService.applyDiscount(100.0, null), EPS);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\n\t"})
    void applyDiscount_blankCode_returnsSubtotal(String code) {
        assertEquals(123.45, discountService.applyDiscount(123.45, code), EPS);
    }

    @ParameterizedTest
    @CsvSource({
            // code, subtotal, expected
            "STUDENT10, 100.0, 90.0",
            "student10, 100.0, 90.0",        // case-insensitive
            "BLACKFRIDAY, 100.0, 70.0",
            "blackfriday, 100.0, 70.0",      // case-insensitive
            "WELCOME, 100.0, 100.0"          // default branch (no discount)
    })
    void applyDiscount_knownAndDefaultPaths(String code, double subtotal, double expected) {
        assertEquals(expected, discountService.applyDiscount(subtotal, code), EPS);
    }

    @Test
    void applyDiscount_invalid_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> discountService.applyDiscount(100.0, "INVALID"));
    }
}