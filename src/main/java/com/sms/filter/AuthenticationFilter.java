package com.sms.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter({
    "/students",
    "/add-student",
    "/add-student-form",
    "/edit-student",
    "/delete-student",
   "/dashboard.jsp"
})
public class AuthenticationFilter implements Filter {
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		
		
		System.out.println("AuthenticationFilter executed");
		
		
		
		HttpServletRequest req = (HttpServletRequest) request;
		
		HttpServletResponse resp = (HttpServletResponse) response;
		
		
		HttpSession session = req.getSession(false);
		
		
		
		boolean loggedIn = session !=null && session.getAttribute("loggedInUser") != null;
		
		
		
		
		if(loggedIn) {
			chain.doFilter(request, response);
		} else {
			resp.sendRedirect(req.getContextPath() + "/login-page");
		}
		
	}

}
