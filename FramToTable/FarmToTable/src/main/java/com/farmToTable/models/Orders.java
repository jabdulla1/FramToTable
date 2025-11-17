package com.farmToTable.models;

import java.time.LocalTime;

/*
 * create table if not exists Orders ( 
order_id long primary key auto_increment,
foreign key  (retailer_id) references Users(user_id) ON DELETE CASCADE,
foreign key  (produce_id) references Produce(produce_id) ON DELETE CASCADE,
quantity_ordered long,
total_price double,
status enum('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED') not null,
payment_status enum('PAID', 'UNPAID') not null,
created_at timestamp,
updated_at timestamp
);
 * 
 */

public class Orders {
	int order_id;
	int retailer_id;
	int produce_id;
	long quantity_ordered;
	double total_price;
	Status status;
	Payment_Status payment_status;
	LocalTime created_at;
	LocalTime updated_at;
	
	
	public Orders() {
		super();
	}

	
	public Orders(int order_id, int retailer_id, int produce_id, long quantity_ordered, double total_price,
			Status status, Payment_Status payment_status, LocalTime created_at, LocalTime updated_at) {
		super();
		this.order_id = order_id;
		this.retailer_id = retailer_id;
		this.produce_id = produce_id;
		this.quantity_ordered = quantity_ordered;
		this.total_price = total_price;
		this.status = status;
		this.payment_status = payment_status;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}


	public Orders(int order_id, int retailer_id, int produce_id, long quantity_ordered, double total_price,
			Status status, Payment_Status payment_status) {
		super();
		this.order_id = order_id;
		this.retailer_id = retailer_id;
		this.produce_id = produce_id;
		this.quantity_ordered = quantity_ordered;
		this.total_price = total_price;
		this.status = status;
		this.payment_status = payment_status;
	}
	
	public Orders(int order_id, int retailer_id, long quantity_ordered, Status status) {
		super();
		this.order_id = order_id;
		this.retailer_id = retailer_id;
		this.quantity_ordered = quantity_ordered;
		this.status = status;
	}
	
	public int getOrder_id() {
		return order_id;
	}


	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}


	public int getRetailer_id() {
		return retailer_id;
	}


	public void setRetailer_id(int retailer_id) {
		this.retailer_id = retailer_id;
	}


	public int getProduce_id() {
		return produce_id;
	}


	public void setProduce_id(int produce_id) {
		this.produce_id = produce_id;
	}


	public long getQuantity_ordered() {
		return quantity_ordered;
	}


	public void setQuantity_ordered(long quantity_ordered) {
		this.quantity_ordered = quantity_ordered;
	}


	public double getTotal_price() {
		return total_price;
	}


	public void setTotal_price(double total_price) {
		this.total_price = total_price;
	}


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}


	public Payment_Status getPayment_status() {
		return payment_status;
	}


	public void setPayment_status(Payment_Status payment_status) {
		this.payment_status = payment_status;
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
		return "Orders [order_id=" + order_id + ", retailer_id=" + retailer_id + ", produce_id=" + produce_id
				+ ", quantity_ordered=" + quantity_ordered + ", total_price=" + total_price + ", status=" + status
				+ ", payment_status=" + payment_status + ", created_at=" + created_at + ", updated_at=" + updated_at
				+ "]";
	}
	
	
	
}
