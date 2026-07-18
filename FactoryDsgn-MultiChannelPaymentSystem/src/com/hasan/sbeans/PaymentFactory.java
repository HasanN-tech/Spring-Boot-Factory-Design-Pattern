package com.hasan.sbeans;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFactory {
	@Autowired
	private Map<String, Payment> paymentMap;
	
	public Payment getPayment(String type) {
		if(type.equalsIgnoreCase("credit") ||
			type.equalsIgnoreCase("debit") ||
			type.equalsIgnoreCase("upi"))
		return paymentMap.get(type); 
		else throw new IllegalArgumentException("Invalid Payment Type!");
	}
}
