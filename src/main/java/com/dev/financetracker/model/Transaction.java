package com.dev.financetracker.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity                   // Tells Spring this is a database table
@Table(name = "transactions")
@Getter @Setter           // Lombok: automatically generates getters and setters
@NoArgsConstructor        // Lombok: creates a constructor with no arguments
@AllArgsConstructor       // Lombok: creates a constructor with all arguments
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    
    private Double amount;

    private String category; // e.g., Food, Rent, Salary

    private LocalDate date;

    private String type;     // e.g., INCOME or EXPENSE
}