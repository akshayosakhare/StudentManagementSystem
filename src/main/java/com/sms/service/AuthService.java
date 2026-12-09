package com.sms.service;

import com.sms.dao.UserDAO;
import com.sms.dao.impl.UserDAOImpl;
import com.sms.model.Users;

public class AuthService {
	
	private UserDAO userDAO = new UserDAOImpl();
	
	
	
	public Users authenticate(String username, String password) {
		
		if(username == null || username.trim().isEmpty()) {
			return null;
		}
		
		
		if(password == null || password.trim().isEmpty()) {
			return null;
		}
		
		
		return userDAO.login(username, password);
	}

}
