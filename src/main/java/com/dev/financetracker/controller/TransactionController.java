package com.dev.financetracker.controller;

import com.dev.financetracker.model.Transaction;
import com.dev.financetracker.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController            // Tells Spring this class handles web requests
@RequestMapping("/api/transactions") // The base URL for all endpoints in this file
public class TransactionController {

    private final TransactionRepository repository;

    // Constructor injection: Spring automatically gives us the repository
    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    @PostMapping           // Handles POST requests to create new data
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return repository.save(transaction);
    }

    @GetMapping            // Handles GET requests to see all data
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }
}