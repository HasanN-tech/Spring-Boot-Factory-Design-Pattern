package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("biryani")
public class Biryani implements Food {

	@Override
	public String prepareFood() {
		return "Preparing Biryani";
	}

}
