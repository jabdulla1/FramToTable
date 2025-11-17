package com.farmToTable.models;

public enum Payment_Status {

	//('PAID', 'UNPAID')
	
	PAID("PAID"),
	UNPAID("UNPAID");
	
private final String type;
    
    Payment_Status(String type) {
        this.type = type;
    }
    
    public String Type() {
        return type;
    }
}
