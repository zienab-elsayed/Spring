package com.hibernate.modelTask3;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Order_1 {
     @Id
	 private Integer id;
	 
	 private String orderName;
	 
	 private String quantaty;
	 
	 @ManyToMany
	 @JoinTable(name="Cus_Ord"
	   ,joinColumns=@JoinColumn(name="Order_id")
     ,inverseJoinColumns=@JoinColumn(name="Customer_id"))
	 private List<Customer_1> customer;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getOrderName() {
		return orderName;
	}

	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}

	public String getQuantaty() {
		return quantaty;
	}

	public void setQuantaty(String quantaty) {
		this.quantaty = quantaty;
	}
	 
	 
	 
	
}
