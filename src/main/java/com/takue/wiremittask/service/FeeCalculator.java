/*
original function

def calculate_fee(amount):
    fee = amount * 0.3
    if fee < 2:
        fee == 2
    return round(fee)


three problems to be addressed:

1. function has 0.3:        this calculates 30%. It should be 0.03
2. function has fee==2:     this compares value of fee to  instead of assigning minimum fee
3. function has round(fee): this rounds to a whole number instead of to 2 decimal places


 */

package com.takue.wiremittask.service;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FeeCalculator {

    private static final BigDecimal FEE_RATE = new BigDecimal("0.03");
    private static final BigDecimal MINIMUM_FEE = new BigDecimal("2.00");

    private static final BigDecimal MIN_AMOUNT = new BigDecimal("10.00");
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("1000.00");

    public BigDecimal calculateFee(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Transfer amount is required");
        }

        if (amount.compareTo(MIN_AMOUNT) < 0 || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be between USD 10.00 and USD 1000.00");
        }

        // 3% of the amount, rounded to 2 decimal places
        BigDecimal fee = amount.multiply(FEE_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        // Apply the USD 2.00 minimum
        if (fee.compareTo(MINIMUM_FEE) < 0) {
            return MINIMUM_FEE;
        }

        return fee;
    }
}