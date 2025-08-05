package com.smartbank.smartbank.controller;

import com.smartbank.smartbank.model.Transfer;
import com.smartbank.smartbank.model.User;
import com.smartbank.smartbank.service.TransferService;
import com.smartbank.smartbank.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private TransferService transferService;

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        List<User> users = userService.getAllUsers();
        List<Transfer> transfers = transferService.getAllTransfers();
        model.addAttribute("users", users);
        model.addAttribute("transfers", transfers);
        return "admin";
    }
}
