package com.farmToTable.models;

public class DeliveryJoinOrders {
	int delivery_id;
	int order_id;
	int retailer_id;
	int produce_id;
	long quantity_ordered;
	Delivery_Status delivery_status;
	String tracking_number;
	String current_location;
	
	
	public DeliveryJoinOrders() {
		super();
	}

	
	


	public DeliveryJoinOrders(int delivery_id, int order_id, int retailer_id, int produce_id, long quantity_ordered,
			Delivery_Status delivery_status, String tracking_number, String current_location) {
		super();
		this.delivery_id = delivery_id;
		this.order_id = order_id;
		this.retailer_id = retailer_id;
		this.produce_id = produce_id;
		this.quantity_ordered = quantity_ordered;
		this.delivery_status = delivery_status;
		this.tracking_number = tracking_number;
		this.current_location = current_location;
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


	public int getRetailer_id() {
		return retailer_id;
	}


	public void setRetailer_id(int retailer_id) {
		this.retailer_id = retailer_id;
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
		return current_location;
	}


	public void setCurrent_loction(String current_location) {
		this.current_location = current_location;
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
	
	
	
	
}
