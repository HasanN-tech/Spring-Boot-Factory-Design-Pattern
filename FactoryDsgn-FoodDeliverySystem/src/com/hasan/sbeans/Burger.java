package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("burger")
public class Burger implements Food {

	@Override
	public String prepareFood() {
		return "Preparing Burger";
	}

}
