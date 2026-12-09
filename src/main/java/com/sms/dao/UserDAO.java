package com.sms.dao;

import com.sms.model.Users;

public interface UserDAO {
	
	Users login(String username, String password);

}
