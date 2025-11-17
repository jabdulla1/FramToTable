package com.farmToTable.utilities;

import java.sql.SQLException;

import com.farmToTable.models.Role;

public interface IRegisterUsers {
	void registerUsers(SingletonConnection sConn, String username, String password, String email, String contact_info, 
			Role role) throws SQLException;
}
