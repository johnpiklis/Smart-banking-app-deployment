package com.smartbank.smartbank.service;

import com.smartbank.smartbank.model.Transaction;
import com.smartbank.smartbank.model.User;
import com.smartbank.smartbank.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public void addTransaction(User user, String type, double amount, String description) {
        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);
    }
}
