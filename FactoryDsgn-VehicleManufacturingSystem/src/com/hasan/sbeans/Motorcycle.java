package com.hasan.sbeans;

import com.hasan.entity.Vehicle;

public class Motorcycle implements Vehicle {
	private String engine;
	private int topSpeed;
	
	
	public Motorcycle(String engine, int topSpeed) {
		super();
		this.engine = engine;
		this.topSpeed = topSpeed;
	}


	@Override
	public String getDescription() {
		return "Description: Bike with "+engine+" engine, "+topSpeed+" km/h speed";
	}

}
