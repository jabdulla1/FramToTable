package com.farmToTable.models;

public enum Role {


    FARMER("FARMER"),
    RETAILER("RETAILER"),
    CONSUMER("CONSUMER");

    private final String type;
    
    Role(String type) {
        this.type = type;
    }
    
    public String Type() {
        return type;
    }

	
	
}
