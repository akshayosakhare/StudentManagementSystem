package com.sms.util;

import java.security.SecureRandom;
import java.util.Base64;

public final class CsrfTokenUtil {
	
	
	private static final SecureRandom RANDOM = new SecureRandom();
	
	
	
	private CsrfTokenUtil() {
		
	}
	
	
	
	
	
	
	public static String generateToken() {
		
		byte[] bytes = new byte[32];
		
		
		RANDOM.nextBytes(bytes);
		
		
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
		
	}

}
