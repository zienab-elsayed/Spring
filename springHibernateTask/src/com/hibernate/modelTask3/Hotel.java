package com.hibernate.modelTask3;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

 

@Entity
public class Hotel {
    @Id
	private Integer id;
	
    @Column(nullable=false,unique=true)
	private String hotelName;
	
	private String adderss;
	@Column(nullable=false)
	private Integer roomNumber;
	
	@OneToMany(mappedBy="hotel")
	private List<Room> room;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public String getAdderss() {
		return adderss;
	}

	public void setAdderss(String adderss) {
		this.adderss = adderss;
	}

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}
	
	
	
}
