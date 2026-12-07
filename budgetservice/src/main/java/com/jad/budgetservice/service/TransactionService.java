package com.jad.budgetservice.service;

import com.jad.budgetservice.model.Transaction;
import com.jad.budgetservice.model.User;
import com.jad.budgetservice.repository.TransactionRepository;
import com.jad.budgetservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    public Transaction saveTransaction(Long userId, Transaction transaction) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Utente non trovato."));
        transaction.setUser(user);
        return transactionRepository.save(transaction);
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElse(null);
    }

    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    @Transactional
    public void deleteTransaction(Long userId, Long transactionId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utente non trovato con ID: " + userId));

        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transazione non trovata con ID: " + transactionId));

        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("La transazione non appartiene all'utente con ID: " + userId);
        }

        transactionRepository.deleteById(transactionId);
    }


}
