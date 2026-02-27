package com.example.shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrder_startsCreated_withEmptyItems() {
        Order o = new Order();
        assertEquals(OrderStatus.CREATED, o.getStatus());
        assertNotNull(o.getItems());
        assertEquals(0, o.getItems().size());
    }

    @Test
    void addItem_whenCreated_addsItem() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 1, 1.0));
        assertEquals(1, o.getItems().size());
    }

    @Test
    void addItem_whenNotCreated_throwsIllegalStateException() {
        Order o = new Order();

        // Human refinement: keep tests in same package to access package-private methods
        o.setStatus(OrderStatus.PAID);

        assertThrows(IllegalStateException.class,
                () -> o.addItem(new OrderItem("A", 1, 1.0)));
    }
}