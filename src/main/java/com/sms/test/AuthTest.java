package com.sms.test;

import com.sms.model.Users;
import com.sms.service.AuthService;

public class AuthTest {
	
	
	public static void main(String[] args) {
		
		
		AuthService service = new AuthService();
		//use your password here
		Users user = service.authenticate("admin", "admin123");
		
		if(user != null) {
			System.out.println("Login success");
			
			System.out.println(user.getRole());
			
		} else {
			System.out.println("invalid credentials");
		}
	}

}
