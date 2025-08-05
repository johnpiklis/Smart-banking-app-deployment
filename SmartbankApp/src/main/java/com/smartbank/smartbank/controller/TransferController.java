package com.smartbank.smartbank.controller;

import com.smartbank.smartbank.model.Transfer;
import com.smartbank.smartbank.model.User;
import com.smartbank.smartbank.service.TransferService;
import com.smartbank.smartbank.service.UserService;
import com.smartbank.smartbank.service.TransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TransferController {

    @Autowired
    private UserService userService;

    @Autowired
    private TransferService transferService;

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/transfer")
    public String transferForm() {
        return "transfer";
    }

    @PostMapping("/transfer")
    public String transferMoney(@RequestParam String recipientUsername,
                                @RequestParam double amount,
                                @RequestParam(required = false) String note,
                                Authentication auth,
                                Model model) {

        User sender = userService.findByUsername(auth.getName()).orElse(null);
        User recipient = userService.findByUsername(recipientUsername).orElse(null);

        if (sender == null || recipient == null) {
            model.addAttribute("error", "User not found.");
            return "transfer";
        }

        if (sender.getAccountBalance() < amount) {
            model.addAttribute("error", "Insufficient balance.");
            return "transfer";
        }

        // Deduct and credit balances
        sender.setAccountBalance(sender.getAccountBalance() - amount);
        recipient.setAccountBalance(recipient.getAccountBalance() + amount);

        // Save users
        userService.save(sender);
        userService.save(recipient);

        // Save transfer
        Transfer transfer = new Transfer();
        transfer.setSender(sender);
        transfer.setRecipient(recipient);
        transfer.setAmount(amount);
        transfer.setNote(note != null ? note : "Transfer from " + sender.getUsername());
        transferService.saveTransfer(transfer);

        // Record transactions for both users
        transactionService.addTransaction(sender, "TRANSFER", -amount, "Transfer to " + recipient.getUsername());
        transactionService.addTransaction(recipient, "TRANSFER", amount, "Received from " + sender.getUsername());

        return "redirect:/dashboard";
    }
}
