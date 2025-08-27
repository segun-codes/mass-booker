package com.example.massbookerbe.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="appointments")
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private long apptId;
	
	@Column(name="appt_date")
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate apptDate;
	
	@Column(name="appt_time")
	@JsonFormat(pattern = "HH:mm:ss")
	private LocalTime apptTime;
	
	@Column(name="appt_detail")
	private String apptDetail; 
	
	@Column(name="parish_name")
	private String parishName;
	
	@ManyToOne(cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
	@JoinColumn(name="user_id")
	private User user;
	
	public Appointment() {}
	
	public Appointment(LocalDate apptDate, LocalTime apptTime, String apptDetail, String parishName) {
		this.apptDate = apptDate;
		this.apptTime = apptTime;
		this.apptDetail = apptDetail;
		this.parishName = parishName;
	}
	
	public void setApptId(long apptId) {
		this.apptId = apptId;
	}

	public long getApptId() {
		return apptId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public LocalDate getApptDate() {
		return apptDate;
	}

	public void setApptDate(LocalDate apptDate) {
		this.apptDate = apptDate;
	}

	public LocalTime getApptTime() {
		return apptTime;
	}

	public void setApptTime(LocalTime apptTime) {
		this.apptTime = apptTime;
	}
	
	public String getApptDetail() {
		return apptDetail;
	}

	public void setApptDetail(String apptDetail) {
		this.apptDetail = apptDetail;
	}

	public String getParishName() {
		return parishName;
	}

	public void setParishName(String parishName) {
		this.parishName = parishName;
	}

	@Override
	public String toString() {
		return "Appointment [apptId=" + apptId + ", apptDate=" + apptDate + ", apptTime=" + apptTime + ", apptDetail="
				+ apptDetail + ", parishName=" + parishName + ", user=" + user + "]";
	}	
}
