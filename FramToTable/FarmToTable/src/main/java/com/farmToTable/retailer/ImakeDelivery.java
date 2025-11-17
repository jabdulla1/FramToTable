package com.farmToTable.retailer;

import java.sql.SQLException;

import com.farmToTable.models.Payment_Status;
import com.farmToTable.models.Status;
import com.farmToTable.utilities.SingletonConnection;

public interface ImakeDelivery {
	
	void MakeDelivery(SingletonConnection conn, int retailerID, int produceID, long quantity, double totalCost, String status, String payment_status, String currentLoc )throws SQLException;     
}
