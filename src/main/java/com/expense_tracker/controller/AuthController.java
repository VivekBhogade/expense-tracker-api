package com.expense_tracker.controller;

import com.expense_tracker.entity.User;
import com.expense_tracker.repository.UserRepository;
import com.expense_tracker.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;

	// NEW: We need these to save the user!
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	// NEW: Updated Constructor to inject everything
	public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserRepository userRepository,
			PasswordEncoder passwordEncoder) {
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// --- THIS WAS MISSING ---
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		// 1. Hash the password (turning "password123" into "$2a$10$...")
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		// 2. Assign the default role
		user.setRole("ROLE_USER");

		// 3. Save to Database
		return userRepository.save(user);
	}
	// ------------------------

	@PostMapping("/login")
	public String login(@RequestBody User loginRequest) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
		return jwtUtil.generateToken(loginRequest.getUsername());
	}
}