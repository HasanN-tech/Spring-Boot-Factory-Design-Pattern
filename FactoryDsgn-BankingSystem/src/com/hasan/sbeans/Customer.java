package com.hasan.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hasan.entity.Bank;
import com.hasan.entity.BankFactory;

@Component
public class Customer {
	private int customerId;
	private String cName;
	private Bank bank;
	
	@Autowired
	private BankFactory bf;

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public void setBank(String bank) {
		this.bank = bf.createBank(bank);
	}
	public void deposit(double amount) {
		IO.println(bank.deposit(amount));
	}
	public void withdraw(double amount) {
		IO.println(bank.withdraw(amount));
	}
	public void displayDetails() {
		IO.println("ID: "+customerId);
		IO.println("Name: "+cName);
		IO.println(bank);
	}
	
	
	
	
}
