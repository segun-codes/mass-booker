package com.example.massbookerbe.service;

import java.util.List;

import com.example.massbookerbe.entity.Appointment;



public interface AppointmentService {
	Appointment findById(long id);
	List<Appointment> findAll();
	Appointment save(Appointment appt);
}
