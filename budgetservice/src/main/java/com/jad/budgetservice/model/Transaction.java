package com.jad.budgetservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//il valore della chiave primaria viene generato automaticamente dal database
    private Long id;

    @Column(nullable = false)
    private String amount;

    @Column(name="transaction_date", nullable = false)
    private String transactionDate;

    @Column(name="description",nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // Getter e setter per 'user'
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public String getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public Long getId() {
        return id;
    }

    //toString
    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", amount='" + amount + '\'' +
                ", transactionDate='" + transactionDate + '\'' +
                ", description='" + description + '\'' +
                ", user=" + user +
                '}';
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }
}
