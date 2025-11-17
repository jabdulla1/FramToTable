package com.farmToTable.models;

import java.time.LocalTime;

/*
 * create table if not exists Delivery( 
delivery_id long primary key auto_increment,
foreign key  (order_id) references Orders(order_id) ON DELETE CASCADE,
delivery_status enum('IN_PROGRESS','OUT_FOR_DELIVERY','DELIVERED', 'FAILED'),
tracking_number varchar(255),
current_location varchar(255),
delivery_time_estimate timestamp,
created_at timestamp,
updated_at timestamp
);

 * 
 */

public class Delivery {
	
	int delivery_id;
	int order_id;
	Delivery_Status delivery_status;
	String tracking_number;
	String current_loction;
	LocalTime created_at;
	LocalTime updated_at;
	
	
	public Delivery() {
		super();
	}


	public Delivery(int delivery_id, int order_id, Delivery_Status delivery_status, String tracking_number,
			String current_loction, LocalTime created_at, LocalTime updated_at) {
		super();
		this.delivery_id = delivery_id;
		this.order_id = order_id;
		this.delivery_status = delivery_status;
		this.tracking_number = tracking_number;
		this.current_loction = current_loction;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}


	public int getDelivery_id() {
		return delivery_id;
	}


	public void setDelivery_id(int delivery_id) {
		this.delivery_id = delivery_id;
	}


	public int getOrder_id() {
		return order_id;
	}


	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}


	public Delivery_Status getDelivery_status() {
		return delivery_status;
	}


	public void setDelivery_status(Delivery_Status delivery_status) {
		this.delivery_status = delivery_status;
	}


	public String getTracking_number() {
		return tracking_number;
	}


	public void setTracking_number(String tracking_number) {
		this.tracking_number = tracking_number;
	}


	public String getCurrent_loction() {
		return current_loction;
	}


	public void setCurrent_loction(String current_loction) {
		this.current_loction = current_loction;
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
		return "Delivery [delivery_id=" + delivery_id + ", order_id=" + order_id + ", delivery_status="
				+ delivery_status + ", tracking_number=" + tracking_number + ", current_loction=" + current_loction
				+ ", created_at=" + created_at + ", updated_at=" + updated_at + "]";
	}
	
	
	
	
	

}
