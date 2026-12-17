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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	private AuthService authService = new AuthService();
	
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		
		String username = request.getParameter("username");
		
		String password = request.getParameter("password");
		
		
		Users user = authService.authenticate(username, password);
		
		
		
		if(user != null) {
			
			
			HttpSession session = request.getSession();
			
			request.changeSessionId();
			
			session.setAttribute("loggedInUser", user);
			
			
			response.sendRedirect(request.getContextPath() + "/dashboard");
			
			
		} else {
			
			
			request.setAttribute("error", "Invalid username or password");
			
			
			request.getRequestDispatcher("/WEB-INF/views/login-page").forward(request, response);
		}
	}

}
