package com.jad.budgetservice.controller;

import com.jad.budgetservice.model.Transaction;
import com.jad.budgetservice.model.TransactionDTO;
import com.jad.budgetservice.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Endpoint per creare una nuova transazione associata a un utente
    @PostMapping("/user/{userId}")
    public ResponseEntity<Transaction> createTransaction(@PathVariable Long userId, @RequestBody Transaction transaction) {
        System.out.println("Ricevuto: " + transaction + " per l'utente con ID " + userId);
        Transaction savedTransaction = transactionService.saveTransaction(userId, transaction);
        if(savedTransaction != null) {
            return ResponseEntity.ok(savedTransaction);
        } else {
            return ResponseEntity.badRequest().body(null);
        }
    }


    // Endpoint per ottenere una transazione in base al suo ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        Transaction transaction = transactionService.getTransactionById(id);
        if (transaction != null) {
            return ResponseEntity.ok(transaction);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoint per ottenere tutte le transazioni di un determinato utente
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByUserId(@PathVariable Long userId) {
        List<Transaction> transactions = transactionService.getTransactionsByUserId(userId);
        List<TransactionDTO> transactionDTOs = transactions.stream()
                .map(TransactionDTO::new) // Usa il costruttore di TransactionDTO che accetta un Transaction
                .collect(Collectors.toList());
        return ResponseEntity.ok(transactionDTOs);
    }

    @DeleteMapping("/user/{userId}/transactions/{transactionId}")
    public ResponseEntity<?> deleteTransaction(@PathVariable Long userId, @PathVariable Long transactionId) {
        try {
            transactionService.deleteTransaction(userId, transactionId);
            return ResponseEntity.ok().body("Transazione eliminata con successo.");
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }



}
