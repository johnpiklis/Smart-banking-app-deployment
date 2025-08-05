package com.smartbank.smartbank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartbank.smartbank.model.Transaction; // ✅ This is your actual entity
import com.smartbank.smartbank.model.User;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser(User user);
}
