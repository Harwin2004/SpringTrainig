package com.example.trialInSpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.trialInSpringSecurity.model.User;
import com.example.trialInSpringSecurity.repository.UserRepository;

@Service
public class FirstService {
	
	@Autowired
	UserRepository repo;
	
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	public User register(User user) {
		user.setUserPassword(encoder.encode(user.getUserPassword()));
		return repo.save(user);
	}

	public String getToken(User user) {
		authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getUserPassword()));
		String token = jwtTokenUtil.generateToken(user.getUsername());
		return token;
	}
	
}
