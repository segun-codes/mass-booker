package com.example.massbookerbe.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.massbookerbe.entity.Appointment;
import com.example.massbookerbe.entity.User;



public interface UserRepository 
			extends JpaRepository<User, Integer> {

}
