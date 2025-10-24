package com.hibernate.modelTask3;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Car {
	
	    @Id
	    private String carId;
	    @Column(nullable=false , unique=true)
	    private String model;
	    @Column(nullable=false )
	    private int year;
	    @Column(nullable=false)
	    private String color;
	    @Column(nullable=false , unique=true)
	    private String plateNumber;
	    @Column(nullable=false , unique=true)
	    private String VIN;
	    @Column(nullable=false )
	    private String engineSize;
	    @Column(nullable=false )
	    private String fuelType;
	    @Column(nullable=false )
	    private int numberOfDoors;
	    
	    @ManyToOne
	    private Driver driver;
	    
	    public String getCarId() {
			return carId;
		}
		public void setCarId(String carId) {
			this.carId = carId;
		}
		public String getModel() {
			return model;
		}
		public void setModel(String model) {
			this.model = model;
		}
		public int getYear() {
			return year;
		}
		public void setYear(int year) {
			this.year = year;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
		public String getPlateNumber() {
			return plateNumber;
		}
		public void setPlateNumber(String plateNumber) {
			this.plateNumber = plateNumber;
		}
		public String getVIN() {
			return VIN;
		}
		public void setVIN(String vIN) {
			VIN = vIN;
		}
		public String getEngineSize() {
			return engineSize;
		}
		public void setEngineSize(String engineSize) {
			this.engineSize = engineSize;
		}
		public String getFuelType() {
			return fuelType;
		}
		public void setFuelType(String fuelType) {
			this.fuelType = fuelType;
		}
		public int getNumberOfDoors() {
			return numberOfDoors;
		}
		public void setNumberOfDoors(int numberOfDoors) {
			this.numberOfDoors = numberOfDoors;
		}
		

}
