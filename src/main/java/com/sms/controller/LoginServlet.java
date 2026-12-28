package com.sms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.sms.model.Users;
import com.sms.service.AuthService;
import com.sms.util.CsrfTokenUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	private final AuthService authService = new AuthService();
	
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		
		request.setCharacterEncoding("UTF-8");
		
		
		String username = request.getParameter("username");
		
		String password = request.getParameter("password");
		
		
		
		
		if(username == null || 
				username.trim().isEmpty() ||
				password == null ||
				password.isEmpty() ) {
			
			
			
			request.setAttribute("error", "username and password are required");
			
			
			request.getRequestDispatcher("WEB-INF/views/login.jsp").forward(request, response);
			
			return;
			
		}
		
		
		
		
		
		
		Users user = authService.authenticate(username, password);
		
		
		
		if(user == null) {
			
			
			
			request.setAttribute("error", "invalid username or password");
			
			
			request.getRequestDispatcher("WEB-INF/views/login.jsp").forward(request, response);
			
			
			
			return;
			
		}
			
			
			HttpSession session = request.getSession(false);
			
			
			if(session == null) {
				
				
				session = request.getSession(true);
				
				
				
			} else {
			
				request.changeSessionId();
			}
			
			session.setAttribute("loggedInUser", user);
			
			
			//session.setMaxInactiveInterval(30 * 60);
			
			
			
			
			session.setAttribute("csrfToken", CsrfTokenUtil.generateToken());
			
			
			
			
			
			response.sendRedirect(request.getContextPath() + "/dashboard");
			
			
		
	}

}
