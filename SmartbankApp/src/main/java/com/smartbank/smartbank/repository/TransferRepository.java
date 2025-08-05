package com.smartbank.smartbank.repository;

import com.smartbank.smartbank.model.Transfer;
import com.smartbank.smartbank.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findBySender(User sender);
    List<Transfer> findByRecipient(User recipient);
}
