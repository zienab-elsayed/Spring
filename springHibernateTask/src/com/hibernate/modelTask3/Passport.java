package com.hibernate.modelTask3;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity 
public class Passport {
	
	@Id
	 private Integer passport_number;
	 
	 private String fullName;
	 
	 private String nationality;
	 
	 private String gender;
	 
	 @OneToOne(mappedBy="passport")
	 private User_1 user;
	 
	public Integer getPassport_number() {
		return passport_number;
	}
	public void setPassport_number(Integer passport_number) {
		this.passport_number = passport_number;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	 
	 
	 
	
	
	
	
	

}
