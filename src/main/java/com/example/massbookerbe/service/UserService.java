package com.example.massbookerbe.service;

import java.util.List;

import com.example.massbookerbe.entity.Appointment;
import com.example.massbookerbe.entity.User;



public interface UserService {
	User findById(int id);
	List<User> findAll();
	User save(User user);
}
