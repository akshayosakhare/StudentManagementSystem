package com.sms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sms.dao.UserDAO;
import com.sms.exception.DataAccessException;
import com.sms.model.Users;
import com.sms.util.DBUtil;

public class UserDAOImpl implements UserDAO{

	@Override
	public Users findByUsername(String username) {
		// TODO Auto-generated method stub
		
		
		String sql = "SELECT id, username, password, role FROM users WHERE username = ?";
		
		
		try(
				
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			
			
					ps.setString(1, username);
					
					
					try( ResultSet rs = ps.executeQuery()) {
						
						
						if(rs.next()) {
							
							Users user = new Users();
							
							
							user.setId(rs.getInt("id"));
							
							user.setUsername(rs.getString("username"));
							
							user.setPassword(rs.getString("password"));
							
							user.setRole(rs.getString("role"));
							
							
							return user;
					}
						
					}
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new DataAccessException("unable to retrive user", e);
		}
		
		
		
		return null;
	}

}
