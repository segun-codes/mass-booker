package com.example.massbookerbe.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.massbookerbe.entity.Appointment;



public interface AppointmentRepository 
			extends JpaRepository<Appointment, Long> {

}
