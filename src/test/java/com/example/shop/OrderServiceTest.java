package com.example.shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private static final double EPS = 1e-12;
    private final OrderService orderService = new OrderService();

    @Test
    void processOrder_invalidPayment_null_cancelsAndReturnsZero() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 2, 10.0));

        double total = orderService.processOrder(o, "STUDENT10", null);

        assertEquals(0.0, total, EPS);
        assertEquals(OrderStatus.CANCELLED, o.getStatus()); // post-condition
    }

    @Test
    void processOrder_invalidPayment_crypto_cancelsAndReturnsZero() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 1, 10.0));

        double total = orderService.processOrder(o, null, "crypto");

        assertEquals(0.0, total, EPS);
        assertEquals(OrderStatus.CANCELLED, o.getStatus()); // post-condition
    }

    @Test
    void processOrder_unknownPayment_throwsAndLeavesStatusCreated() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 1, 10.0));

        assertThrows(UnsupportedOperationException.class,
                () -> orderService.processOrder(o, null, "bank-transfer"));

        // Human refinement: verify post-condition (state unchanged on exception)
        assertEquals(OrderStatus.CREATED, o.getStatus());
    }

    @Test
    void processOrder_validPayment_noDiscount_marksPaid_andAddsTax() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 2, 10.0)); // subtotal 20

        double total = orderService.processOrder(o, null, "card");
        // discountedTotal = 20.0, tax = 4.0, final = 24.0
        assertEquals(24.0, total, EPS);
        assertEquals(OrderStatus.PAID, o.getStatus()); // post-condition
    }

    @Test
    void processOrder_validPayment_withDiscount_marksPaid_andAddsTax() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 5, 10.0)); // subtotal 50

        double total = orderService.processOrder(o, "BLACKFRIDAY", "paypal");
        // discountedTotal = 35.0, tax = 7.0, final = 42.0
        assertEquals(42.0, total, EPS);
        assertEquals(OrderStatus.PAID, o.getStatus()); // post-condition
    }
}