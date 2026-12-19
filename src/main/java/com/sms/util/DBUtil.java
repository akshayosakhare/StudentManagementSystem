package com.sms.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
	
	private static String url;
	private static String username;
	private static String password;
	
	
	static {
		
		try {
			
			
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			
			Properties props = new Properties();
			
			
			try(InputStream input =
					DBUtil.class
					.getClassLoader()
					.getResourceAsStream("db.properties")) {
				
				
				if(input == null) {
					throw new IOException("Database configuration file not found");
				}
			
			
			
			props.load(input);
			
			}
			
			
			url = requireProperty(props, "db.url");
			username = requireProperty(props, "db.username");
			password = requireProperty(props, "db.password");
			
			
			
			
			
			
		} catch (IOException | ClassNotFoundException e) {


			throw new ExceptionInInitializerError("Failed to initialize database configuration: "
					+ e.getClass().getSimpleName());
		}
	}
	
	
	private DBUtil() {
		//util class shall not be instantiated
	}
	
	
	
	
	
	
	private static String requireProperty(Properties props, String key) throws IOException {
		
		
		
		String value = props.getProperty(key);
		
		
		
		if(value == null || value.trim().isEmpty()) {
			
			
			throw new IOException("Missing required database configuration: "+key);
			
		}
		
		return value;
	}
	
	
	
	
	
	public static Connection getConnection() throws SQLException {
		
		return DriverManager.getConnection(
				url,
				username,
				password
				);
	}

}
