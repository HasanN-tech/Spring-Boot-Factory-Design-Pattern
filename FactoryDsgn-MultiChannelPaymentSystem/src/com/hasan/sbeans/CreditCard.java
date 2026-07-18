package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("credit")
public class CreditCard implements Payment {

	@Override
	public String pay(double amount) {
		double amt=amount-amount*0.1;
		return "Paid "+amt+ " using Credit Card, getting 10% discount.";
	}

}
