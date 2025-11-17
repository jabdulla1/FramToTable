package com.farmToTable.models;

public enum Delivery_Status {
//'IN_PROGRESS','OUT_FOR_DELIVERY','DELIVERED', 'FAILED'
	
	IN_PROGRESS("IN_PROGRESS"),
	OUT_FOR_DELIVERY("OUT_FOR_DELIVERY"),
	DELIVERED("DELIVERED"),
	FAILED("FAILED");
	
private final String type;
    
	Delivery_Status(String type) {
        this.type = type;
    }
    
    public String Type() {
        return type;
    }

}
