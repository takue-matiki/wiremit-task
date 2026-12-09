package com.takue.wiremittask.dto;


import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class CreateTransferRequest {

    @NotNull(message = "Customer ID is required")
    @Positive(message = "Customer ID must be positive")
    private Long customerId;

    @NotNull(message = "Recipient ID is required")
    @Positive(message = "Recipient ID must be positive")
    private Long recipientId;

    @NotNull(message = "Transfer amount is required")
    @DecimalMin(
            value = "10.00",
            message = "Minimum transfer amount is USD 10.00"
    )
    @DecimalMax(
            value = "1000.00",
            message = "Maximum transfer amount is USD 1000.00"
    )
    @Digits(
            integer = 10,
            fraction = 2,
            message = "Amount must have at most two decimal places"
    )
    private BigDecimal amount;

    public Long getCustomerId() {
        return customerId;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}

