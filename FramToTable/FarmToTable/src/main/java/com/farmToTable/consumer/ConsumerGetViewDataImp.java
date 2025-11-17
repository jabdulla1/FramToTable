package com.farmToTable.consumer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.farmToTable.models.DeliveryJoinOrders;
import com.farmToTable.models.Delivery_Status;
import com.farmToTable.utilities.SingletonConnection;

public class ConsumerGetViewDataImp implements IConsumerGetViewData {

	public List<DeliveryJoinOrders> getViewData(SingletonConnection conn) throws SQLException {

		String use = "use farmtotable";
		Statement stm = conn.getConnection().createStatement(); 
		stm.execute(use);
		
		//getting consumer order list
		String deliveryJOrders="SELECT * FROM Orders LEFT JOIN Delivery ON orders.order_id = Delivery.order_id UNION SELECT * FROM Orders RIGHT JOIN Delivery ON Orders.order_id = Delivery.order_id";
		Statement stmDJO = conn.getConnection().createStatement();
		ResultSet setDeliveryJOrders = stmDJO.executeQuery(deliveryJOrders);
		
		List<DeliveryJoinOrders> deliveryJoinOrders = new ArrayList<DeliveryJoinOrders>();
		//converting Result set to List;
	
		while(setDeliveryJOrders.next()) {
			if(setDeliveryJOrders.getInt("delivery_id")!=0) {
			deliveryJoinOrders.add(new DeliveryJoinOrders(setDeliveryJOrders.getInt("delivery_id"),setDeliveryJOrders.getInt("order_id") , setDeliveryJOrders.getInt("retailer_id"),
					setDeliveryJOrders.getInt("produce_id"),setDeliveryJOrders.getLong("quantity_ordered"),Delivery_Status.valueOf(setDeliveryJOrders.getString("delivery_status").toUpperCase()),setDeliveryJOrders.getString("tracking_number"),
					setDeliveryJOrders.getString("current_location")));
			}
		}
		//returning the List so it can be displayed
		return deliveryJoinOrders;
	}

}
