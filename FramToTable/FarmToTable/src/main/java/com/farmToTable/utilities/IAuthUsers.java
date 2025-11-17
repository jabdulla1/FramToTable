package com.farmToTable.utilities;

import java.sql.SQLException;

import com.farmToTable.models.Role;
import com.farmToTable.models.Users;

public interface IAuthUsers {
	Users doAuthUsers(SingletonConnection sConn, String username, String password, Role role) throws SQLException;
}
