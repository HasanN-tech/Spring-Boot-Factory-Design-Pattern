package com.hasan.sbeans;

import org.springframework.stereotype.Component;

@Component("sms")
public class SMS implements Notification {

	@Override
	public String sendNotification(String message) {
		// TODO Auto-generated method stub
		return "SMS sent: "+message;
	}

}
