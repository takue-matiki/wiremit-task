package com.takue.wiremittask.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FeeCalculatorTest {

    private final FeeCalculator calculator = new FeeCalculator();

    @ParameterizedTest
    @CsvSource({
            "10.00,    2.00",   // lower boundary: 3% = 0.30, minimum applies
            "66.66,    2.00",   // 3% = 1.9998, rounds to 2.00
            "66.67,    2.00",   // 3% = 2.0001, rounds to 2.00
            "100.00,   3.00",   // exactly 3%
            "100.50,   3.02",   // 3.015 rounds up (HALF_UP)
            "500.00,  15.00",
            "1000.00, 30.00"    // upper boundary
    })
    void calculatesFeeForAmountsInRange(String amount, String expectedFee) {
        BigDecimal fee = calculator.calculateFee(new BigDecimal(amount));

        assertThat(fee).isEqualByComparingTo(new BigDecimal(expectedFee));
    }

    @Test
    void feeAlwaysHasTwoDecimalPlaces() {
        assertThat(calculator.calculateFee(new BigDecimal("500")).scale()).isEqualTo(2);
        assertThat(calculator.calculateFee(new BigDecimal("10")).scale()).isEqualTo(2);
    }

    @Test
    void rejectsNullAmount() {
        assertThatThrownBy(() -> calculator.calculateFee(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource({
            "-100.50",
            "9.99",       // just below the minimum
            "1000.01",    // just above the maximum

    })
    void rejectsAmountsOutsideAllowedRange(String amount) {
        assertThatThrownBy(() -> calculator.calculateFee(new BigDecimal(amount)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("between USD 10.00 and USD 1000.00");
    }
}