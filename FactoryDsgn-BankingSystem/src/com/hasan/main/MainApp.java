package com.hasan.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.hasan.config.AppConfig;
import com.hasan.sbeans.Customer;

public class MainApp {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
			Customer c=ctx.getBean(Customer.class);
			c.setCustomerId(111);
			c.setcName("Hasan");
			c.setBank("HDFC");
			c.deposit(5000);
			c.withdraw(2000);
			c.displayDetails();
			IO.println("-----------------------------");
			c.setCustomerId(222);
			c.setcName("Nawab");
			c.setBank("SBI");
			c.deposit(4000);
			c.withdraw(5000);
			c.displayDetails();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
