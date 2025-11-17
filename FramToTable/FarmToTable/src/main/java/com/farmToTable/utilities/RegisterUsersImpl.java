package com.farmToTable.utilities;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.farmToTable.models.Role;

public class RegisterUsersImpl implements IRegisterUsers{

	public void registerUsers(SingletonConnection sConn, String username, String password, String email,
			String contact_info, Role role) throws SQLException {
		
		String use = "use farmtotable";
		Statement stm = sConn.getConnection().createStatement(); 
		stm.execute(use);

		//inserting into Users table
		
		String insert ="insert into Users(username, password, email, role, contact_info) "
				+ "values(?,?,?,?,?)";
		
		PreparedStatement ps = sConn.getConnection().prepareStatement(insert);
		ps.setString(1, username);
		ps.setString(2,password);
		ps.setString(3,email);
		ps.setString(4,role.toString().toUpperCase());
		ps.setString(5,contact_info);
		
		int count =ps.executeUpdate();
		
		if(count >0) {
			System.out.println("data inserted");
		}else {
			System.out.println("data not inserted");
		}

	}

}
