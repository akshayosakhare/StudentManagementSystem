package com.sms.test;

import java.sql.Connection;

import com.sms.util.DBUtil;

public class ConnectionTest {
	
	public static void main(String[] args) {
		
		
		try {
			
			Connection con = DBUtil.getConnection();
			
			if(con != null) {
				System.out.println("Database connected successfully");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
