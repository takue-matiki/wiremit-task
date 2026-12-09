package com.takue.wiremittask.repository;


import com.takue.wiremittask.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}

