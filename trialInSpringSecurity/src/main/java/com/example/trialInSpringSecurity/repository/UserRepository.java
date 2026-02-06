package com.example.trialInSpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.trialInSpringSecurity.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	public User findByUsername(String username);

}
