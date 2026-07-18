package com.hasan.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.hasan.config.AppConfig;
import com.hasan.sbeans.VehicleService;

public class MainApp {

//	@SuppressWarnings("resource")
	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class)){
		VehicleService s=ctx.getBean(VehicleService.class);
		IO.println(s.createVehicle("car", "diesel"));
		IO.println(s.createVehicle("truck", "diesel"));
		IO.println(s.createVehicle("motorcycle", "electric"));
		
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
