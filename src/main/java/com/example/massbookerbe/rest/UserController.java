package com.example.massbookerbe.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.massbookerbe.entity.User;
import com.example.massbookerbe.service.UserServiceImpl;



@RestController
@RequestMapping("/api")
public class UserController {
	private UserServiceImpl userServiceImpl;
	
	@Autowired
	public UserController(UserServiceImpl userServiceImpl) {
		this.userServiceImpl = userServiceImpl;
	}
	
	@GetMapping("/user/{userId}")
	public User getUser(@PathVariable int userId) {
		
		return new User();
	}
	
	@GetMapping("/user")
	public List<User> getUsers() {
		List<User> users = userServiceImpl.findAll();
		//return users;
		
		return new ArrayList<>();
	}
}
