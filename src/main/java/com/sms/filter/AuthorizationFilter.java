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

import com.sms.model.Users;
@WebFilter(
			{
				"/add-student",
				"/edit-student",
				"/delete-student",
				"/students/add.jsp",
				"/students/edit.jsp"
				
			})
public class AuthorizationFilter implements Filter{
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest req = (HttpServletRequest) request;
		
		HttpServletResponse resp = (HttpServletResponse) response;
		
		
		HttpSession session = req.getSession(false);
		
		
		if(session == null ||session.getAttribute("loggedInUser") == null) {

		    resp.sendRedirect(
		            req.getContextPath()
		            + "/login.jsp"
		    );

		    return;
		}
		
		
		Users user = (Users)session.getAttribute("loggedInUser");
		
		
		
		if(user.getRole().equals("ADMIN")) {
			
			chain.doFilter(request, response);
			
		} else {
			resp.sendRedirect(req.getContextPath() + "/accessDenied.jsp");
		}
		
		
		System.out.println("Authorization filter executed");
		
	}

}
