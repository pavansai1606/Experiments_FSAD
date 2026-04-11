package com.klu.controller;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.config.JwtUtil;
import com.klu.dto.AuthResponse;
import com.klu.dto.LoginRequest;
import com.klu.dto.RegisterRequest;
import com.klu.model.User;
import com.klu.repo.UserRepo;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	AuthenticationManager authManager;

	@Autowired
	JwtUtil jwtUtil;

	@Autowired
	UserRepo repo;

	@Autowired
	PasswordEncoder encoder;

	// register
	@PostMapping("/register")
	public  Map<String, String> register(@Valid @RequestBody RegisterRequest req) {
		User user = new User();
	    user.setUsername(req.getUsername());
		user.setPassword(encoder.encode(req.getPassword()));
		user.setRole(req.getRole());
		
		repo.save(user);
		return Map.of("message", "User Registered Successfully");
	}

	// login
	@PostMapping("/login")
	public Map<String, String> login(@Valid @RequestBody LoginRequest req) {
		authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						req.getUsername(), req.getPassword()));
		User user = repo.findByUsername(req.getUsername()).get();
		
		String token = jwtUtil.generateToken(req.getUsername(),user.getRole());
		return Map.of(
				"token", token,
				"role", user.getRole()
				);
	}

	@GetMapping("/oauth-success")
	public void oauthSuccess(HttpServletResponse response,
	                         Authentication authentication) throws IOException {

	    String username = authentication.getName();

	    Optional<User> userOpt = repo.findByUsername(username);

	    User user;

	    if (userOpt.isEmpty()) {
	        user = new User();
	        user.setUsername(username);
	        user.setPassword("");
	        user.setRole("USER");

	        repo.save(user);
	    } else {
	        user = userOpt.get();
	    }

	    //Generate token WITH ROLE
	    String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

	    //Redirect to HOME (not dashboard)
	    response.sendRedirect("http://localhost:5173/oauth-success?token=" + token);
	}
	
	@PostMapping("/refresh")
	public AuthResponse refresh(@RequestHeader("Authorization") String header) {

	    String token = header.substring(7);

	    String username = jwtUtil.extractUsername(token);
	    String role = jwtUtil.extractRole(token); //ADD THIS

	    String newToken = jwtUtil.generateToken(username, role); //INCLUDE ROLE

	    return new AuthResponse(newToken);
	}
}
