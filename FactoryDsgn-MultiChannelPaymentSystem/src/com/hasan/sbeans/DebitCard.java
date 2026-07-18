package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("debit")
public class DebitCard implements Payment {

	@Override
	public String pay(double amount) {
		double amt=amount-amount*0.05;
		return "Paid "+amt+ " using Debit Card, getting 5% discount.";
	}

}
