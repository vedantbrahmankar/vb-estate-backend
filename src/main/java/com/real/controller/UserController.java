package com.real.controller;

import java.util.Optional;


import org.springframework.web.bind.annotation.PathVariable;

import com.real.model.User;
import com.real.service.UserService;

public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
	}
	public Optional<User> getUserByEmail(@PathVariable String email){
		return userService.findByEmail(email);
	}

}
