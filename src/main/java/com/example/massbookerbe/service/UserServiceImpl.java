package com.example.massbookerbe.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.massbookerbe.dao.AppointmentRepository;
import com.example.massbookerbe.dao.UserRepository;
import com.example.massbookerbe.entity.Appointment;
import com.example.massbookerbe.entity.User;


@Service
public class UserServiceImpl implements UserService {
	private UserRepository userDAO;
	
	@Autowired
	public UserServiceImpl(UserRepository userDAO) {
		this.userDAO = userDAO;
	}
	
	@Override
	public List<User> findAll() {
		return userDAO.findAll();
	}

	@Override
	public User save(User user) {
		return userDAO.save(user);
	}

	@Override
	public User findById(int id) {
		User user = null;
		
		Optional<User> option = userDAO.findById(id);
		
		if(option.isPresent()) {
			user = option.get();
		}
		
		return user;
	}
}
