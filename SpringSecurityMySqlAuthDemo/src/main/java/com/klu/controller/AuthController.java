package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.User;
import com.klu.repo.UserRepo;

@RestController
public class AuthController {
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private PasswordEncoder encoder;
	@GetMapping("/")
	public String home() {
		return "Welcome to Home page";
	}
	@PostMapping("/save")
	public String register(@RequestBody User user) {
		//encode the password which is available in the current user object
		user.setPassword(encoder.encode(user.getPassword()));
		userRepo.save(user);
		return "User Registered Sucessfully";
	}
	@GetMapping("/admin")
	public String adminHome() {
		return "Welcome to admin dashboard";
	}
	@GetMapping("/dashboard")
	public String  dashboard() {
		return "Welcome to the dashboard";
	}
}
