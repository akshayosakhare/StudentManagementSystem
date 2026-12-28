package com.sms.service;

import java.util.Arrays;

import com.sms.dao.UserDAO;
import com.sms.dao.impl.UserDAOImpl;
import com.sms.model.Users;
import com.sms.security.LoginAttemptTracker;
import com.sms.util.PasswordUtil;

public class AuthService {
	
	private final UserDAO userDAO = new UserDAOImpl();
	
	
	private static final LoginAttemptTracker attemptTracker = new LoginAttemptTracker();
	
	
	
	public Users authenticate(String username, String password) {
		
		if(username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
			return null;
		}
		
		
		if(username.length() > 50 || password.length() > 128) {
			return null;
		}
		
		
		String normalizedUsername = username.trim();
		
		if(attemptTracker.isLocked(normalizedUsername)) {
			return null;
		}
		
		
		Users user = userDAO.findByUsername(normalizedUsername);
		
		
		
		if(user == null) {
			attemptTracker.recordFailure(normalizedUsername);
			
			return null;
		}
		
		
		
		
		char[] passwordChars = password.toCharArray();
		
		boolean validPassword;
		
		
		
		try {
			
			
				validPassword = PasswordUtil.verifyPassword(passwordChars, user.getPassword());
		
		
		} finally {
			
				Arrays.fill(passwordChars, '\0');
		}
		
		
		
		if(!validPassword) {
			
			attemptTracker.recordFailure(normalizedUsername);
			
			return null;
		}
		
		
		
		
		attemptTracker.recordSuccess(normalizedUsername);
		
		
		
		//create separate object for session
		Users authenticatedUser = new Users();
		
		authenticatedUser.setId(user.getId());
		authenticatedUser.setUsername(user.getUsername());
		authenticatedUser.setRole(user.getRole());
		
		
		
		return authenticatedUser;
		
		
		
		
		
	}

}
