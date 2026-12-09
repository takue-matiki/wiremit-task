package com.takue.wiremittask.service;


import com.takue.wiremittask.dto.CreateTransferRequest;
import com.takue.wiremittask.dto.TransferResponse;
import com.takue.wiremittask.entity.*;
import com.takue.wiremittask.exception.*;
import com.takue.wiremittask.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class TransferService {

    private final CustomerRepository customerRepository;
    private final RecipientRepository recipientRepository;
    private final TransferRepository transferRepository;
    private final FeeCalculator feeCalculator;

    public TransferService(
            CustomerRepository customerRepository,
            RecipientRepository recipientRepository,
            TransferRepository transferRepository,
            FeeCalculator feeCalculator) {

        this.customerRepository = customerRepository;
        this.recipientRepository = recipientRepository;
        this.transferRepository = transferRepository;
        this.feeCalculator = feeCalculator;
    }

    // CREATE TRANSFER
    @Transactional
    public TransferResponse createTransfer(
            CreateTransferRequest request) {

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found"
                        ));

        Recipient recipient = recipientRepository
                .findById(request.getRecipientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Recipient not found"
                        ));

        // Verify recipient ownership
        if (!recipient.getCustomer().getId()
                .equals(customer.getId())) {

            throw new IllegalArgumentException(
                    "Recipient does not belong to this customer"
            );
        }

        BigDecimal amount = request.getAmount();

        BigDecimal fee = feeCalculator.calculateFee(amount);

        BigDecimal total = amount.add(fee);

        Transfer transfer = new Transfer();

        transfer.setCustomerId(customer.getId());
        transfer.setRecipientId(recipient.getId());
        transfer.setAmount(amount);
        transfer.setFee(fee);
        transfer.setTotal(total);
        transfer.setStatus(TransferStatus.PENDING);
        transfer.setCreatedAt(OffsetDateTime.now());

        Transfer savedTransfer =
                transferRepository.save(transfer);

        return toResponse(savedTransfer);
    }

    // GET TRANSFER BY ID
    @Transactional(readOnly = true)
    public TransferResponse getTransfer(Long id) {

        Transfer transfer = transferRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Transfer not found"
                        ));

        return toResponse(transfer);
    }

    // CANCEL TRANSFER
    @Transactional
    public TransferResponse cancelTransfer(Long id) {

        Transfer transfer = transferRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Transfer not found"
                        ));

        if (transfer.getStatus() != TransferStatus.PENDING) {

            throw new TransferConflictException(
                    "Only PENDING transfers can be cancelled"
            );
        }

        transfer.setStatus(TransferStatus.CANCELLED);

        Transfer updatedTransfer =
                transferRepository.save(transfer);

        return toResponse(updatedTransfer);
    }

    // GET CUSTOMER TRANSFERS
    @Transactional(readOnly = true)
    public List<TransferResponse> getCustomerTransfers(
            Long customerId,
            TransferStatus status) {

        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException(
                    "Customer not found"
            );
        }

        List<Transfer> transfers;

        if (status == null) {

            transfers = transferRepository
                    .findByCustomerIdOrderByCreatedAtDesc(
                            customerId
                    );

        } else {

            transfers = transferRepository
                    .findByCustomerIdAndStatusOrderByCreatedAtDesc(
                            customerId,
                            status
                    );
        }

        return transfers.stream()
                .map(this::toResponse)
                .toList();
    }

    // ENTITY TO DTO CONVERSION
    private TransferResponse toResponse(Transfer transfer) {

        return new TransferResponse(
                transfer.getId(),
                transfer.getCustomerId(),
                transfer.getRecipientId(),
                transfer.getAmount(),
                transfer.getFee(),
                transfer.getTotal(),
                transfer.getStatus(),
                transfer.getCreatedAt()
        );
    }
}
