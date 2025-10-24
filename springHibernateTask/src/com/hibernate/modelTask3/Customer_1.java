package com.hibernate.modelTask3;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Customer_1 {
   @Id
	private Integer cut_di;
	
	private String name;
	
	@ManyToMany
	private List<Order_1> order;

	public Integer getCut_di() {
		return cut_di;
	}

	public void setCut_di(Integer cut_di) {
		this.cut_di = cut_di;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
