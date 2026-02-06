package com.example.trialInSpringSecurity.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.trialInSpringSecurity.model.User;
import com.example.trialInSpringSecurity.repository.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{

	@Autowired
	UserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


		User user = repo.findByUsername(username);
		
		if (user == null) throw new UsernameNotFoundException("Username not found");
		
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername())
				.password(user.getUserPassword())
				.authorities(Collections.emptyList())
				.build();
	}

}
