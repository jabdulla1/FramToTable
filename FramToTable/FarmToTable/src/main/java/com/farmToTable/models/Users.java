package com.farmToTable.models;

import java.time.LocalTime;

public class Users {
	/*
	 * create table if not exists Users (
user_id long primary key auto_increment,
username varchar(255),
password varchar(255),
email varchar(255) unique,
role enum('FARMER', 'RETAILER','CONSUMER'),
contact_info varchar(255),
created_at timestamp,
updated_at timestamp
); 
	 * 
	 */
	
	int user_id;
	String username;
	String password;
	String email;
	Role role;
	String contact_info;
	LocalTime created_at;
	LocalTime updated_at;
	
	
	public Users() {
		super();
		this.created_at= LocalTime.now();
		this.updated_at = LocalTime.now();
	}

	

	public Users(int user_id, String username, String password, String email, Role role, String contact_info,
			LocalTime created_at, LocalTime updated_at) {
		super();
		this.user_id = user_id;
		this.username = username;
		this.password = password;
		this.email = email;
		this.role = role;
		this.contact_info = contact_info;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}


	
	
	
	public Users(int user_id, String username, String password, String email, Role role, String contact_info,
			LocalTime updated_at) {
		super();
		this.user_id = user_id;
		this.username = username;
		this.password = password;
		this.email = email;
		this.role = role;
		this.contact_info = contact_info;
		this.updated_at = updated_at;
	}



	public int getUser_id() {
		return user_id;
	}


	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Role getRole() {
		return role;
	}


	public void setRole(Role role) {
		this.role = role;
	}


	public String getContact_info() {
		return contact_info;
	}


	public void setContact_info(String contact_info) {
		this.contact_info = contact_info;
	}


	public LocalTime getCreated_at() {
		return created_at;
	}


	public void setCreated_at(LocalTime created_at) {
		this.created_at = created_at;
	}


	public LocalTime getUpdated_at() {
		return updated_at;
	}


	public void setUpdated_at(LocalTime updated_at) {
		this.updated_at = updated_at;
	}


	@Override
	public String toString() {
		return "Users [user_id=" + user_id + ", username=" + username + ", password=" + password + ", email=" + email
				+ ", role=" + role + ", contact_info=" + contact_info + ", created_at=" + created_at + ", updated_at="
				+ updated_at + "]";
	}
	

	
	
	
}
