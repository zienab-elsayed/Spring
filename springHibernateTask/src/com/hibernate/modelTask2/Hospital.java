package com.hibernate.modelTask2;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Hospital {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false , unique=true)
	private String name;
	@Column(nullable=false)
	private Integer numberOfDoctors;
	
	@Column(nullable=false)
	private Integer numberOfPatient;
	
	@OneToMany(mappedBy="hospital")
	private List<Doctor> doctors;
	
	@ManyToMany
	private List<Patient> patients; 

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getNumberOfDoctors() {
		return numberOfDoctors;
	}

	public void setNumberOfDoctors(Integer numberOfDoctors) {
		this.numberOfDoctors = numberOfDoctors;
	}

	public Integer getNumberOfPatient() {
		return numberOfPatient;
	}

	public void setNumberOfPatient(Integer numberOfPatient) {
		this.numberOfPatient = numberOfPatient;
	}
	
	

}
