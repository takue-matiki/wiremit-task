package com.takue.wiremittask.dto;


import com.takue.wiremittask.entity.TransferStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransferResponse(
        Long id,
        Long customerId,
        Long recipientId,
        BigDecimal amount,
        BigDecimal fee,
        BigDecimal total,
        TransferStatus status,
        OffsetDateTime createdAt
) {
}

