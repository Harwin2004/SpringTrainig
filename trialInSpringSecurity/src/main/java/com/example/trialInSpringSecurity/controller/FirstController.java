package com.example.trialInSpringSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.trialInSpringSecurity.model.User;
import com.example.trialInSpringSecurity.service.FirstService;

@RestController
public class FirstController {
	
	@Autowired
	FirstService service;
	
	@GetMapping("/greet")
	User greeting() {
		return new User();
	}
	
	@PostMapping("/register")
	User register(@RequestBody User user) {
		return service.register(user);
	}
	
	@PostMapping("/login")
	String getAuthToken(@RequestBody User user) {
		return service.getToken(user);
	}
	
	@PostMapping("/auth/login")
	public String getToken(@RequestBody User user) {
	    return service.getToken(user);
	}
	
	@GetMapping("/auth/test-login")
	public String testLogin(@RequestParam String username, @RequestParam String password) {
	    User user = new User();
	    user.setUsername(username);
	    user.setUserPassword(password);
	    return service.getToken(user); // returns JWT
	}
}
