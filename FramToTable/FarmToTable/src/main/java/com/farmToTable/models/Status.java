package com.farmToTable.models;

public enum Status {

	//('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED')
	PENDING("PENDING"),
	CONFIRMED("CONFIRMED"),
	SHIPPED("SHIPPED"),
	DELIVERED("DELVERED"),
	CANCELLED("CANCELLED");
	
	
private final String type;
    
    Status(String type) {
        this.type = type;
    }
    
    public String Type() {
        return type;
    }

}
