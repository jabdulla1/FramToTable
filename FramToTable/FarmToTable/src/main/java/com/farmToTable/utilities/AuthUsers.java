package com.farmToTable.utilities;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalTime;

import com.farmToTable.models.Role;
import com.farmToTable.models.Users;

public class AuthUsers implements IAuthUsers{

	public Users doAuthUsers(SingletonConnection sConn, String username, String password, Role role)
			throws SQLException {
		
		
		String use = "use farmtotable";
		Statement stm = sConn.getConnection().createStatement(); 
		stm.execute(use);
		//getting user credentials
		String userVaild2="select * from Users where username = ? and password = ?";
		PreparedStatement ps= sConn.getConnection().prepareStatement(userVaild2);
		ps.setString(1, username.trim());
		ps.setString(2, password.trim());
		
		ResultSet set = ps.executeQuery();
		
		//checking if user is found
		
		boolean setTrue = false;
		if(set.next())
			setTrue=true;
	
		//making user and returning it
		
		Users users = null;
		
		if(setTrue &&!set.getString("username").isEmpty()) {
			users = new Users(set.getInt(1), set.getString("username"),set.getString("password"), set.getString("email"),
					role, set.getString("contact_info"),LocalTime.now());
		}
		
		
		
		return users;
	}

	
}
