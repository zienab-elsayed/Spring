package com.hibernate.modelTask3;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
@Entity
public class Employee_2 {
    @Id
	private Integer Emp_id;
	
	private String name;
	
	private String jobTitle;
	
	private float salary;
	
	@ManyToOne
	private Department_2 department2;

	public Integer getEmp_id() {
		return Emp_id;
	}

	public void setEmp_id(Integer emp_id) {
		Emp_id = emp_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	
}
