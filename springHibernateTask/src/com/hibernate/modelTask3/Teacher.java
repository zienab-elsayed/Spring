package com.hibernate.modelTask3;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

 

@Entity
public class Teacher {
	@Id
	private Integer id;
	@Column(nullable=false)
	private String name;
	
	private Integer salary;
	
	@ManyToMany
	@JoinTable(joinColumns=@JoinColumn(name="Te_id")
    ,inverseJoinColumns=@JoinColumn(name="Su_id"))
	private List<Subject> subject;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(Integer salary) {
		this.salary = salary;
	}
	
	 

}
