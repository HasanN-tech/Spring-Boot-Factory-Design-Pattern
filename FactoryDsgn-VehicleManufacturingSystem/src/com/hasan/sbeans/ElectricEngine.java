package com.hasan.sbeans;

import org.springframework.stereotype.Component;

import com.hasan.entity.Engine;

@Component("electric")
public class ElectricEngine implements Engine {
	@Override
	public String getEngineType() {
		return "Electric";
	}

}
