package com.farmToTable.models;

import java.time.LocalTime;

public class Produce {

	/*
	 * create table if not exists Produce (
produce_id long primary key auto_increment,
foreign key  (farmer_id) references Users(user_id) ON DELETE CASCADE,
produce_name varchar(255),
price double,
quantity long,
delivery_options varchar(255),
created_at timestamp,
updated_at timestamp
);
	 * 
	 */
	
	int produce_id;
	int farmer_id;
	String produce_name;
	double price;
	long quanity;
	String delivery_options;
	LocalTime created_at;
	LocalTime updated_at;
	
	
	public Produce() {
		super();
		this.created_at = LocalTime.now();
		this.updated_at = LocalTime.now();
	}


	public Produce(int produce_id, int farmer_id, String produce_name, double price, long quanity,
			String delivery_options, LocalTime created_at, LocalTime updated_at) {
		super();
		this.produce_id = produce_id;
		this.farmer_id = farmer_id;
		this.produce_name = produce_name;
		this.price = price;
		this.quanity = quanity;
		this.delivery_options = delivery_options;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}

	

	public Produce(int produce_id, int farmer_id, String produce_name, double price, long quanity,
			String delivery_options) {
		super();
		this.produce_id = produce_id;
		this.farmer_id = farmer_id;
		this.produce_name = produce_name;
		this.price = price;
		this.quanity = quanity;
		this.delivery_options = delivery_options;
	}


	public int getProduce_id() {
		return produce_id;
	}


	public void setProduce_id(int produce_id) {
		this.produce_id = produce_id;
	}


	public int getFarmer_id() {
		return farmer_id;
	}


	public void setFarmer_id(int farmer_id) {
		this.farmer_id = farmer_id;
	}


	public String getProduce_name() {
		return produce_name;
	}


	public void setProduce_name(String produce_name) {
		this.produce_name = produce_name;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public long getQuanity() {
		return quanity;
	}


	public void setQuanity(long quanity) {
		this.quanity = quanity;
	}


	public String getDelivery_options() {
		return delivery_options;
	}


	public void setDelivery_options(String delivery_options) {
		this.delivery_options = delivery_options;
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
		return "Produce [produce_id=" + produce_id + ", farmer_id=" + farmer_id + ", produce_name=" + produce_name
				+ ", price=" + price + ", quanity=" + quanity + ", delivery_options=" + delivery_options
				+ ", created_at=" + created_at + ", updated_at=" + updated_at + "]";
	}
	
	
	
	
	
}
