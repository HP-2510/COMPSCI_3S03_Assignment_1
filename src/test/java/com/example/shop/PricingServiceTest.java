package com.example.shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    private static final double EPS = 1e-12;
    private final PricingService pricingService = new PricingService();

    @Test
    void calculateSubtotal_emptyOrder_isZero() {
        Order o = new Order();
        assertEquals(0.0, pricingService.calculateSubtotal(o), EPS);
    }

    @Test
    void calculateSubtotal_sumsItemsCorrectly() {
        Order o = new Order();
        o.addItem(new OrderItem("A", 2, 10.0)); // 20
        o.addItem(new OrderItem("B", 1, 5.5));  // 5.5
        assertEquals(25.5, pricingService.calculateSubtotal(o), EPS);
    }

    @Test
    void calculateSubtotal_additivityProperty_metamorphic() {
        // Human refinement: property-style test (stronger than simple expected-value tests)
        Order a = new Order();
        a.addItem(new OrderItem("A", 2, 10.0)); // 20

        Order b = new Order();
        b.addItem(new OrderItem("B", 3, 5.0));  // 15

        Order ab = new Order();
        ab.addItem(new OrderItem("A", 2, 10.0));
        ab.addItem(new OrderItem("B", 3, 5.0));

        double sa = pricingService.calculateSubtotal(a);
        double sb = pricingService.calculateSubtotal(b);
        double sab = pricingService.calculateSubtotal(ab);

        assertEquals(sa + sb, sab, EPS);
    }

    @Test
    void calculateTax_negativeSubtotal_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> pricingService.calculateTax(-0.0001));
    }

    @Test
    void calculateTax_zero_isZero() {
        assertEquals(0.0, pricingService.calculateTax(0.0), EPS);
    }

    @Test
    void calculateTax_positive_isTwentyPercent() {
        assertEquals(20.0, pricingService.calculateTax(100.0), EPS);
        assertEquals(0.2, pricingService.calculateTax(1.0), EPS);
    }
}