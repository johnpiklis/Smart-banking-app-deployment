package com.smartbank.smartbank.service;

import com.smartbank.smartbank.model.Transfer;
import com.smartbank.smartbank.repository.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferService {

    @Autowired
    private TransferRepository transferRepository;

    public void saveTransfer(Transfer transfer) {
        transferRepository.save(transfer);
    }

    public List<Transfer> getAllTransfers() {
        return transferRepository.findAll();
    }
}
