package com.sms.listener;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionTrackerListener implements HttpSessionListener{
	
	
	@Override
	public void sessionCreated(HttpSessionEvent event) {
		
		
		
		AtomicInteger counter = getCounter(event);
		
		
		int count = counter.incrementAndGet();
		
		System.out.println("Session created. Active Sessions : "+ count);
		
		
	}
	
	
	
	@Override
	public void sessionDestroyed(HttpSessionEvent event) {
		
		AtomicInteger counter = getCounter(event);
		
		int count = counter.decrementAndGet();
		
		
		
		System.out.println("Session destroyed. Active Sessions : "+ count);
	}
	
	
	
	
	private AtomicInteger getCounter(HttpSessionEvent event) {
		
		ServletContext context = event.getSession().getServletContext();
		
		
		return(AtomicInteger) context.getAttribute("activeSessions");
		
	}
	
	
	
	

}
