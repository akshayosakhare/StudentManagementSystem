package com.sms.listener;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class ApplicationListener implements ServletContextListener {
	
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		
		
		ServletContext context = sce.getServletContext();
		
		
		context.setAttribute("applicationName", "Student Management System");
		
		
		
		System.out.println("Student Management System started");
		
	}
	
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		
		System.out.println("Student Management System stopped");
	}

}
