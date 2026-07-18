package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("pizza")
public class Pizza implements Food {

	@Override
	public String prepareFood() {
		return "Preparing Pizza";
	}

}
