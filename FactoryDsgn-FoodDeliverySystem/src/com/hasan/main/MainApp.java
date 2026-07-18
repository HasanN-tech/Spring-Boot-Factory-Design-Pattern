package com.hasan.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.hasan.config.AppConfig;
import com.hasan.sbeans.FoodFactory;

public class MainApp {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
			FoodFactory fd=ctx.getBean(FoodFactory.class);
//			String type=IO.readln("Enter Food: ");
			IO.println(fd.getFood(IO.readln("Enter Food: ")).prepareFood());
		}
	}

}
