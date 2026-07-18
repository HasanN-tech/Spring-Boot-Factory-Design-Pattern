package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("email")
public class Email implements Notification {

	@Override
	public String sendNotification(String message) {
		return "Email sent: "+message;
	}

}
