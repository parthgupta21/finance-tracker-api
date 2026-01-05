package com.dev.financetracker.repository;

import com.dev.financetracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // JpaRepository gives us save(), findAll(), findById(), and delete() for free!
}