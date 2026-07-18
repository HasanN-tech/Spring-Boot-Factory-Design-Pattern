package com.hasan.sbeans;

import org.springframework.stereotype.Component;

import com.hasan.entity.Engine;

@Component("diesel")
public class DieselEngine implements Engine {
	@Override
	public String getEngineType() {
		return "Deisel";
	}

}
