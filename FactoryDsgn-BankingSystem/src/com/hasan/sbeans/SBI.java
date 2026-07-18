package com.hasan.sbeans;

import org.springframework.stereotype.Component;

import com.hasan.entity.Bank;

@Component("SBI")
public class SBI implements Bank {
	
	private double amount;

	@Override
	public double getAmount() {
		return amount;
	}

	@Override
	public void setAmount(double amount) {
		this.amount=amount;
	}

	@Override
	public String deposit(double amount) {
		this.amount+=amount;
		return amount+" is deposited.";
	}

	@Override
	public String withdraw(double amount) {
		if(this.amount>=amount) {
			this.amount-=amount;
			return amount+" withdraw";
		}else return "Insufficient Balance! Amount can't be withdrawed";
	}

	@Override
	public String toString() {
		return "SBI [amount=" + amount + "]";
	}
	
	

}
