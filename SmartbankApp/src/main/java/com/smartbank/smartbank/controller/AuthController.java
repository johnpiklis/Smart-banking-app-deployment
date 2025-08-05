package com.smartbank.smartbank.controller;

import com.smartbank.smartbank.*;
import com.smartbank.smartbank.service.UserService;
import com.smartbank.smartbank.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.smartbank.smartbank.model.User;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class AuthController {
	
	@Autowired
	private UserService userservice;
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/register")
	public String register(@ModelAttribute("user") User user) {
		userservice.save(user);
		return "redirect:/login";
		
	}
	
	@GetMapping("/dashboard")
	public String dashboard(Authentication auth, Model model) {
		User user = userservice.findByUsername(auth.getName()).orElseThrow();
		model.addAttribute("user", user);
		return "dashboard";																																			
	}

}
