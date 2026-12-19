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
				"/add-student-form",
				"/edit-student",
				"/delete-student"
				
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
		            + "/login-page"
		    );

		    return;
		}
		
		
		Users user = (Users)session.getAttribute("loggedInUser");
		
		
		
		if("ADMIN".equals(user.getRole())) {
			
			chain.doFilter(request, response);
			
		} else {
			
			//return http 403 forbidden
			resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
			
			req.getRequestDispatcher("WEB-INF/views/error/accessDenied.jsp").forward(request,response);
		}
		
		
//		System.out.println("Authorization filter executed");
		
	}

}
