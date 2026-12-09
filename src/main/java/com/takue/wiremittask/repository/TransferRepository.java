package com.takue.wiremittask.repository;


import com.takue.wiremittask.entity.Transfer;
import com.takue.wiremittask.entity.TransferStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository
        extends JpaRepository<Transfer, Long> {

    List<Transfer> findByCustomerIdOrderByCreatedAtDesc(
            Long customerId
    );

    List<Transfer> findByCustomerIdAndStatusOrderByCreatedAtDesc(
            Long customerId,
            TransferStatus status
    );
}

