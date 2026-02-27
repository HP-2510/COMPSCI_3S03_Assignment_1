package com.example.shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    private static final double EPS = 1e-12;

    @Test
    void constructor_quantityMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", 0, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", -1, 1.0));
    }

    @Test
    void constructor_unitPriceCannotBeNegative() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("X", 1, -0.01));
    }

    @Test
    void getTotalPrice_quantityTimesUnitPrice() {
        OrderItem item = new OrderItem("X", 4, 2.5);
        assertEquals(10.0, item.getTotalPrice(), EPS);
        assertEquals(4, item.getQuantity());
    }
}