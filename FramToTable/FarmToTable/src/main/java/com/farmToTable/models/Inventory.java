package com.farmToTable.models;

import java.time.LocalTime;

/*
 * 
 * create table if not exists Inventory ( 
inventory_id long primary key auto_increment,
foreign key  (produce_id) references Produce(produce_id) ON DELETE CASCADE,
stock_level long,
last_updated timestamp
); 
 * 
 */

public class Inventory {
	int inventory_id;
	int produce_id;
	long stock_level;
	LocalTime last_updated;
	
	
	public Inventory() {
		super();
	}


	public Inventory(int inventory_id, int produce_id, long stock_level, LocalTime last_updated) {
		super();
		this.inventory_id = inventory_id;
		this.produce_id = produce_id;
		this.stock_level = stock_level;
		this.last_updated = last_updated;
	}


	public int getInventory_id() {
		return inventory_id;
	}


	public void setInventory_id(int inventory_id) {
		this.inventory_id = inventory_id;
	}


	public int getProduce_id() {
		return produce_id;
	}


	public void setProduce_id(int produce_id) {
		this.produce_id = produce_id;
	}


	public long getStock_level() {
		return stock_level;
	}


	public void setStock_level(long stock_level) {
		this.stock_level = stock_level;
	}


	public LocalTime getLast_updated() {
		return last_updated;
	}


	public void setLast_updated(LocalTime last_updated) {
		this.last_updated = last_updated;
	}


	@Override
	public String toString() {
		return "Inventory [inventory_id=" + inventory_id + ", produce_id=" + produce_id + ", stock_level=" + stock_level
				+ ", last_updated=" + last_updated + "]";
	}
	
	
}
