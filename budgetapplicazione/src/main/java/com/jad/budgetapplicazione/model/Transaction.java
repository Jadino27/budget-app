package com.jad.budgetapplicazione.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {

    private Long id;
    private Long userId;

    public String description;
    public String amount;
    public String transactionDate;


    public Transaction(String description, String amount, String transactionDate) {
        this.description = description;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    // Getters e setters per ciascun campo
    public Long getId() {
        return id;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getDate() {
        return transactionDate;
    }

    public void setDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "description='" + description + '\'' +
                ", amount=" + amount +
                ", date=" + transactionDate +
                '}';
    }
}

