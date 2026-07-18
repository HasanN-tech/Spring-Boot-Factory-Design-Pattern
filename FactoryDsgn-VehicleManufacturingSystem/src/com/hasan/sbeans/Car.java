package com.hasan.sbeans;

import com.hasan.entity.Vehicle;

public class Car implements Vehicle {
	private String engine;
	private int doors;
	
	public Car(String engine, int doors) {
		super();
		this.engine = engine;
		this.doors = doors;
	}


	@Override
	public String getDescription() {
		return "Description: Car with "+engine+" engine, "+doors+" doors";
	}

}
