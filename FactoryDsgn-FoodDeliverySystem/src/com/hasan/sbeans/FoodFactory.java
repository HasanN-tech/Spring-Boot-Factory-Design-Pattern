package com.hasan.sbeans;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FoodFactory {
	@Autowired
	private Map<String, Food> foodMap;
	
	public Food getFood(String type) {
		if(type.equalsIgnoreCase("pizza") ||
		   type.equalsIgnoreCase("burger") ||
		   type.equalsIgnoreCase("biryani")) {
			Food f=foodMap.get(type);
			return f;
		} else
		throw new IllegalArgumentException("Invalid Item!");
		
	}
}
