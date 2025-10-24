package com.hibernate.modelTask2;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

@Entity
public class Patient {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id;
	
	
	@Column( nullable=false)
	private String name;
	
	@Column( nullable=false)
	private String typeOfDisease;
	
	@ManyToOne // this means that many patients have one doctor  
	@JoinColumn(nullable=false)
	private Doctor doctor;
	
	@ManyToMany
	@JoinTable(name="Patient_hos_id"
			   ,joinColumns=@JoinColumn(name="patients_id")
	           ,inverseJoinColumns=@JoinColumn(name="hospitals_id")
	            
	)
	private List<Hospital> hospitals;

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

	public String getTypeOfDisease() {
		return typeOfDisease;
	}

	public void setTypeOfDisease(String typeOfDisease) {
		this.typeOfDisease = typeOfDisease;
	}
	
}
