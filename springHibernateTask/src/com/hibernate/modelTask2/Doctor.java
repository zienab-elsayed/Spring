package com.hibernate.modelTask2;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Doctor {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY ) 
	private Long id;
	
	
	@Column(unique=true , nullable=false)
	private String userName;
	
	
	@Column(nullable=false)
	private float salary;
	
	@OneToOne(mappedBy="doctor") // the join column will create at the doctor details 
	private DoctorDetails doctorDetails;
	
	
	@ManyToOne()
	private Hospital hospital;
	
	@OneToMany(mappedBy="doctor") // this means that one doctor has Many patients
	private List<Patient> patients;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	
	
}
