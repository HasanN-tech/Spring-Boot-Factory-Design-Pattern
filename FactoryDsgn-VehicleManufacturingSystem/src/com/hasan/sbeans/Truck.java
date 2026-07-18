package com.hasan.sbeans;

import com.hasan.entity.Vehicle;

public class Truck implements Vehicle {
	private String engine;
	private int capacity;
	
	
	public Truck(String engine, int capacity) {
		super();
		this.engine = engine;
		this.capacity = capacity;
	}


	@Override
	public String getDescription() {
		return "Description: Truck with "+engine+" engine, "+capacity+" kg capacity";
	}

}
