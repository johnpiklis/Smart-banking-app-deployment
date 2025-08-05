package com.smartbank.smartbank.service;

import java.util.Optional;

import java.util.List;
import com.smartbank.smartbank.model.User;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartbank.smartbank.model.User;
import com.smartbank.smartbank.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public List<User> getAllUsers() {
        return userRepository.findAll();
    }
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public void save(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		userRepository.save(user);
	}
	
	public Optional<User> findByUsername(String username){
		return userRepository.findByUsername(username);
	}

}
