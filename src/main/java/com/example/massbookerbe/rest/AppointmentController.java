package com.example.massbookerbe.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.massbookerbe.entity.Appointment;
import com.example.massbookerbe.service.AppointmentService;
import com.example.massbookerbe.service.AppointmentServiceImpl;

@RestController
@RequestMapping("/api")
public class AppointmentController {
	private AppointmentServiceImpl apptServiceImp;
	
	@Autowired
	public AppointmentController(AppointmentServiceImpl apptServiceImp) {
		this.apptServiceImp = apptServiceImp;
	}
	
	@GetMapping("/appt/{apptId}")
	public Appointment getAppointment(@PathVariable int apptId){
		Appointment appointment = apptServiceImp.findById(apptId);
		//System.out.println("apptId: " + apptId);
		//apptServiceImp
		
		//return new Appointment();
		return appointment;
	}
	
	@GetMapping("/appt")
	public List<Appointment> getAllAppointments(){
		return new ArrayList<>();
	}
	
	@PostMapping("/appt")
	public Appointment createAppointment(@RequestBody Appointment appt) {		
		Appointment savedAppt = apptServiceImp.save(appt);

		return savedAppt;
	}
	
	@DeleteMapping("/appt/{apptId}")
	public Appointment cancelAppointment() {
		
		return new Appointment();
	}
}
