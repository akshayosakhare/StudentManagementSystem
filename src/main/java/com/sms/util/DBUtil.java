package com.sms.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBUtil {
	
	private static String url;
	private static String username;
	private static String password;
	
	
	static {
		
		try {
			
			
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			System.out.println("MYSQL driver loaded...");
			
			
			
			
			
			
			Properties props = new Properties();
			
			InputStream input =
					DBUtil.class
							.getClassLoader()
							.getResourceAsStream("db.properties");
			
			props.load(input);
			
			url = props.getProperty("db.url");
			username = props.getProperty("db.username");
			password = props.getProperty("db.password");
			
			
			
			
			System.out.println("URL = "+url);
			System.out.println("USER = "+username);
			
			
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public static Connection getConnection() throws Exception {
		
		return DriverManager.getConnection(
				url,
				username,
				password
				);
	}

}
