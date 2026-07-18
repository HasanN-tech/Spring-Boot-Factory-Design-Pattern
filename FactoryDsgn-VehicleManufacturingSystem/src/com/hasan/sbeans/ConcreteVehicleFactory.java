package com.hasan.sbeans;

import org.springframework.stereotype.Component;

import com.hasan.entity.Vehicle;
import com.hasan.entity.VehicleFactory;

@Component
public class ConcreteVehicleFactory implements VehicleFactory {
	
	Vehicle v=null;
	@Override
	public Vehicle createVehicle(String type, String engineType) {
		if(type.equalsIgnoreCase("Car")) {
			v=new Car(engineType, 4);
		}else if(type.equalsIgnoreCase("Truck")) {
			v=new Truck(engineType, 40);
		}
		else v=new Motorcycle(engineType,120);
		return v;
	}

}
