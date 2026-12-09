package com.takue.wiremittask.controller;


import com.takue.wiremittask.dto.CreateTransferRequest;
import com.takue.wiremittask.dto.TransferResponse;
import com.takue.wiremittask.entity.TransferStatus;
import com.takue.wiremittask.service.TransferService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    // POST /transfers
    @PostMapping("/transfers")
    public ResponseEntity<TransferResponse> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        TransferResponse response =
                transferService.createTransfer(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET /transfers/{id}
    @GetMapping("/transfers/{id}")
    public ResponseEntity<TransferResponse> getTransfer(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                transferService.getTransfer(id)
        );
    }

    // PATCH /transfers/{id}/cancel
    @PatchMapping("/transfers/{id}/cancel")
    public ResponseEntity<TransferResponse> cancelTransfer(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                transferService.cancelTransfer(id)
        );
    }

    // GET /customers/{id}/transfers
    @GetMapping("/customers/{id}/transfers")
    public ResponseEntity<?> getCustomerTransfers(
            @PathVariable Long id,
            @RequestParam(required = false) String status) {

        TransferStatus transferStatus = null;

        if (status != null && !status.isBlank()) {

            try {
                transferStatus = TransferStatus.valueOf(
                        status.trim().toUpperCase()
                );

            } catch (IllegalArgumentException ex) {

                return ResponseEntity.badRequest().body(
                        Map.of(
                                "message",
                                "Invalid status. Allowed values: PENDING, PAID, FAILED, CANCELLED"
                        )
                );
            }
        }

        List<TransferResponse> transfers =
                transferService.getCustomerTransfers(
                        id,
                        transferStatus
                );

        return ResponseEntity.ok(transfers);
    }
}
