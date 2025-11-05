package com.springsecurity.teluskoLearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.teluskoLearning.entity.Users;
import com.springsecurity.teluskoLearning.service.UserService;

@RestController
public class UsersController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/user")
	public Users registerUser(@RequestBody Users user) {
		return userService.registerUser(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Users user) {
		return userService.verify(user);
	}
}
