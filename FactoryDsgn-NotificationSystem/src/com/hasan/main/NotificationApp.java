package com.hasan.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.hasan.config.AppConfig;
import com.hasan.sbeans.NotificationFactory;

public class NotificationApp {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
			NotificationFactory nf=ctx.getBean(NotificationFactory.class);
			String type=IO.readln("Enter notification type: ");
			String msg=IO.readln("Enter message: ");
			IO.println(nf.getNotification(type).sendNotification(msg));
		}
	}

}
