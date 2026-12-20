package com.sms.test;

import java.util.Arrays;

import com.sms.util.PasswordUtil;

public class PasswordUtilTest {
	
	
	public static void main(String[] args) {
		
		char[] password = "example-test-password".toCharArray();
		
		char[] wrongPassword = "incorrect-test-password".toCharArray();
		
		
		
		try {
			
			
			String hash1 = PasswordUtil.hashPassword(password);
			
			String hash2 = PasswordUtil.hashPassword(password);
			
			
			
			
			System.out.println("Hashes are different: "+ !hash1.equals(hash2));
			
			
			System.out.println("Correct password accepted: "+ PasswordUtil.verifyPassword(password, hash1));
			
			
			System.out.println("Wrong password rejected: "+ !PasswordUtil.verifyPassword(wrongPassword, hash1));
			
			
			
			
		} finally {
				
			
				Arrays.fill(password, '\0');
				
				
				Arrays.fill(wrongPassword, '\0');
		}
		
	}

}
