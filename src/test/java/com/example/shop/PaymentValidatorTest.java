package com.example.shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PaymentValidatorTest {

    private final PaymentValidator validator = new PaymentValidator();

    @Test
    void isPaymentMethodValid_null_isFalse() {
        assertFalse(validator.isPaymentMethodValid(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"card", "CARD", "paypal", "PayPal"})
    void isPaymentMethodValid_cardAndPaypal_areTrue(String method) {
        assertTrue(validator.isPaymentMethodValid(method));
    }

    @ParameterizedTest
    @ValueSource(strings = {"crypto", "CRYPTO"})
    void isPaymentMethodValid_crypto_isFalse(String method) {
        assertFalse(validator.isPaymentMethodValid(method));
    }

    @Test
    void isPaymentMethodValid_unknown_throwsUnsupportedOperationException() {
        assertThrows(UnsupportedOperationException.class,
                () -> validator.isPaymentMethodValid("bank-transfer"));
    }
}