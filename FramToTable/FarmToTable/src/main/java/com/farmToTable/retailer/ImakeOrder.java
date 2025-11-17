package com.farmToTable.retailer;

import java.sql.SQLException;

import com.farmToTable.utilities.SingletonConnection;

public interface ImakeOrder {
	//farmer_id, retailer_id, produce_id, quantity_ordered, total_price, status, payment_status
	void makeOrder(SingletonConnection conn, int farmerID, int retailerID, int produceID, long quantity)throws SQLException;
}
