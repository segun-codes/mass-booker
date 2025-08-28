package com.example.massbookerbe.service;

import java.util.List;
import java.util.Optional;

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

	@Override
	public Appointment findById(long id) {
		Appointment appointment = null;
		
		Optional<Appointment> option = apptDAO.findById(id);
		
		if(option.isPresent()) {
			appointment = option.get();
		}
		
		return appointment;
	}
}
