package com.sms.listener;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionTrackerListener implements HttpSessionListener{
	
	
	private final AtomicInteger activeSessions = new AtomicInteger(0);
	
	@Override
	public void sessionCreated(HttpSessionEvent event) {
		
		
		int count = activeSessions.incrementAndGet();
		
		
		ServletContext context = event.getSession().getServletContext();
		
		
		
		context.setAttribute("activeSessions", activeSessions);
		
		
		System.out.println("Session created. Active Sessions : "+ count);
		
		
	}
	
	
	
	@Override
	public void sessionDestroyed(HttpSessionEvent event) {
		
		int count = activeSessions.decrementAndGet();
		
		
		
		System.out.println("Session destroyed. Active Sessions : "+ count);
	}

}
