package com.sms.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordUtil {
	
	private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
	
	private static final int ITERATIONS = 600_000;
	
	private static final int SALT_LENGTH = 16;
	
	private static final int KEY_LENGTH = 256;
	
	private static final SecureRandom RANDOM = new SecureRandom();
	
	
	
	private PasswordUtil() {
		
	}
	
	
	
	public static String hashPassword(char[] password) {
		
		
		
		if(password == null || password.length == 0) {
			
			
			throw new IllegalArgumentException("password cannot be empty");
			
		}
		
		
		
		
		
		byte[] salt = new byte[SALT_LENGTH];
		
		RANDOM.nextBytes(salt);
		
		
		
		byte[] hash = deriveKey(password, salt, ITERATIONS);
		
		
		
		
		return "pbkdf2_sha256"
				+ ":"
				+ ITERATIONS
				+ ":"
				+ Base64.getEncoder().encodeToString(salt)
				+ ":"
				+ Base64.getEncoder().encodeToString(hash);	
		
	}
	
	
	
	
	public static boolean verifyPassword(char[] password, String storedHash) {
		
		if(password == null || storedHash == null) {
			return false;
		}
		
		
		
		try {
			
			
			String[] parts = storedHash.split(":");
			
			
			if(parts.length != 4) {
				
				return false;
				
			}
			
			
			
			if(!"pbkdf2_sha256".equals(parts[0])) {
				return false;
			}
			
			
			
			
			int iterations = Integer.parseInt(parts[1]);
			
			if(iterations != ITERATIONS) {
				return false;
			}
			
			
			
			
			byte[] salt = Base64.getDecoder().decode(parts[2]);
			
			byte[] expectedHash = Base64.getDecoder().decode(parts[3]);
			
			
			
			if(salt.length != SALT_LENGTH || expectedHash.length != KEY_LENGTH/8) {
				
				return false;	
			}
			
			
			
			byte[] actualHash = deriveKey(password, salt, iterations);
			
			
			return MessageDigest.isEqual(expectedHash, actualHash);
			
			
			
			
			
			
		} catch(IllegalArgumentException e) {
			
			
			return false;
			
		}
		
		
	}
	
	
	
	
	
	private static byte[] deriveKey(char[] password, byte[] salt, int iterations) {
		
		PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, KEY_LENGTH);
		
		
		
		try {
			
			
			SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
			
			
			return factory.generateSecret(spec).getEncoded();
				
		
		} catch (GeneralSecurityException e) {
			
			throw new IllegalStateException("password hashing failed", e);
			
		} finally {
			
			
			spec.clearPassword();
			
		}
		
		
	}
	

}
