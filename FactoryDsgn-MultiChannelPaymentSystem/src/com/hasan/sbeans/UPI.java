package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("upi")
public class UPI implements Payment {

	@Override
	public String pay(double amount) {
		double amt=amount-amount*0.15;
		return "Paid "+amt+ " using UPI, getting 15% discount.";
	}

}
