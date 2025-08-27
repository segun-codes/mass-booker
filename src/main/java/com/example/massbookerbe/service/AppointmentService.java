package com.example.massbookerbe.service;

import java.util.List;

import com.example.massbookerbe.entity.Appointment;



public interface AppointmentService {
	List<Appointment> findAll();
	Appointment save(Appointment appt);
}
