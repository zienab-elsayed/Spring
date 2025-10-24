package com.hibernate.modelTask1;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Player {
	
	@Id
	@GeneratedValue(strategy =GenerationType.AUTO)  
	private Integer id; 
 
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false, length =10)
	private Integer age;
	
	private boolean status;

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

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}
  
	public Player() {}
	
	
	@Override
	public String toString() {
		return "Player [id=" + id + ", name=" + name + ", age=" + age + ", status=" + status + "]";
	}

	public Player(String name, Integer age, boolean status) {
		super();
		this.name = name;
		this.age = age;
		this.status = status;
	}
	
	
	
}
