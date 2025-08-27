package com.example.massbookerbe.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.massbookerbe.dao.AppointmentRepository;
import com.example.massbookerbe.entity.Appointment;


@Service
public class AppointmentServiceImpl implements AppointmentService {
	private AppointmentRepository apptDAO;
	
	@Autowired
	public AppointmentServiceImpl(AppointmentRepository apptDAO) {
		this.apptDAO = apptDAO;
	}
	
	@Override
	public List<Appointment> findAll() {
		return apptDAO.findAll();
	}

	@Override
	public Appointment save(Appointment appt) {
		return apptDAO.save(appt);
	}
}
