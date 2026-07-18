package com.hasan.sbeans;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {
	@Autowired
	private Map<String, Notification> notificationMap;
	
	public Notification getNotification(String type) {
		Notification n=notificationMap.get(type.toLowerCase());
		if(n==null) throw new IllegalArgumentException("Invalid Notification Type");
		return n;
	}
}
