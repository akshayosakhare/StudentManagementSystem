package com.sms.listener;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;

@WebListener
public class AuthenticatedSessionListener implements HttpSessionAttributeListener{
	
	
	@Override
	public void attributeAdded(HttpSessionBindingEvent event) {
		
		
		if("loggedInUser".equals(event.getName())) {
			
			
			AtomicInteger counter = getCounter(event);
			
			
			int count = counter.incrementAndGet();
			
			
			System.out.println("User authenticated. Authenticated sessions: " + count);
				
		}
			
	}
	
	
	
	
	
	public void attributeRemoved(HttpSessionBindingEvent event) {
		
		
		if("loggedInUser".equals(event.getName())) {
			
			AtomicInteger counter = getCounter(event);
			
			int count = counter.decrementAndGet();
			
			System.out.println("Authentication removed. Authenticated sessions: "+ count);
		}
		
	}
	
	
	
	
	
	public void attributeReplaced(HttpSessionBindingEvent event) {
		
		if("loggedInUser".equals(event.getName())) {
			
			System.out.println("Authenticated user attribute replaced");
		}
	}
	
	
	
	
	
	private AtomicInteger getCounter(HttpSessionBindingEvent event) {
		
		ServletContext context = event.getSession().getServletContext();
		
		
		return(AtomicInteger) context.getAttribute("authenticatedSessions");
	}
	
	

}
