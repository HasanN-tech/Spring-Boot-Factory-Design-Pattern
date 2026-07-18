package com.hasan.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.hasan.config.AppConfig;
import com.hasan.sbeans.PaymentFactory;

public class MainApp {
	void main() {
		try(AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
			PaymentFactory pf=ctx.getBean(PaymentFactory.class);
			IO.println(pf.getPayment(IO.readln("Enter Payment Method: ")).pay(Double.parseDouble(IO.readln("Enter the amount: "))));
		}
	}
}
