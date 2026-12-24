package com.sms.filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(
		{
			"/add-student",
			"/edit-studet",
			"/delete-student",
			"/logout"
		})
public class CsrfFilter implements Filter{
	
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		
		
		HttpServletRequest req = (HttpServletRequest)request;
		
		HttpServletResponse resp = (HttpServletResponse) response;
		
		
		
		
		if(!"POST".equalsIgnoreCase(req.getMethod())) {
			
			chain.doFilter(request, response);
			
			return;
		}
		
		
		HttpSession session = req.getSession(false);
		
		if(session == null || session.getAttribute("loggedInUser") == null) {
			
			
			resp.sendRedirect(req.getContextPath() + "/login-page");
			
			return;
		}
		
		String expectedToken = (String)session.getAttribute("csrfToken");
		
		String submittedToken = request.getParameter("csrfToken");
		
		
		if(
				expectedToken == null || 
				submittedToken == null || 
				!MessageDigest.isEqual(
										expectedToken.getBytes(StandardCharsets.UTF_8), 
										submittedToken.getBytes(StandardCharsets.UTF_8))) {
			
			
			
			
			resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token");
			
			return;
			
		}
		
		chain.doFilter(request, response);
		
	}
	

}
