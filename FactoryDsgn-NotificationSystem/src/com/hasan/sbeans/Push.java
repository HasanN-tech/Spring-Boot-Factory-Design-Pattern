package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("push")
public class Push implements Notification {

	@Override
	public String sendNotification(String message) {
		// TODO Auto-generated method stub
		return "Push notification sent: "+message;
	}

}
