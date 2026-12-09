package com.sms.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sms.dao.UserDAO;
import com.sms.model.Users;
import com.sms.util.DBUtil;

public class UserDAOImpl implements UserDAO{

	@Override
	public Users login(String username, String password) {
		// TODO Auto-generated method stub
		
		
		String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
		
		
		try(
				
				Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);) {
			
			
			
					ps.setString(1, username);
					ps.setString(2, password);
					
					
					try( ResultSet rs = ps.executeQuery()) {
						
						
						if(rs.next()) {
							
							Users users = new Users();
							
							
							users.setId(rs.getInt("id"));
							
							users.setUsername(rs.getString("username"));
							
							users.setPassword(rs.getString("password"));
							
							users.setRole(rs.getString("role"));
							
							
							return users;
					}
						
					} catch (Exception e) {
						e.printStackTrace();
					}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		
		return null;
	}

}
