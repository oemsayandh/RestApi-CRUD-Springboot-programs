package com.company.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="appoinment_details")
public class Appoinmets {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="appointmentId")
	private Long id;
	
	@Column(name="patientName")
	private String patientName;
	
	@Column(name="doctorName")
	private String doctorName;
	
	@Column(name="appointmentDate")
	private Date appointmentDate;
	
	@Column(name="status")
	private String status;
	
	public Appoinmets() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public Date getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	

}
