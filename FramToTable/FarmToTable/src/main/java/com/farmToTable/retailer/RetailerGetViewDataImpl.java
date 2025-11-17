package com.farmToTable.retailer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.farmToTable.models.Orders;
import com.farmToTable.models.Payment_Status;
import com.farmToTable.models.Produce;
import com.farmToTable.models.Status;
import com.farmToTable.utilities.SingletonConnection;

public class RetailerGetViewDataImpl implements IretailerGetViewData{

	public void getViewData(SingletonConnection conn, int id,  List<Produce> produceList, List<Orders> orderList)throws SQLException {
		// TODO Auto-generated method stub
	
		String use = "use farmtotable";
		Statement stm = conn.getConnection().createStatement(); 
		stm.execute(use);
		//getting the all the produce for sell
		//and all of the retailer's orders
		String ProduceVaild="select * from Produce";
		String Orders="select * from Orders where retailer_id  = '"+id+"'";
		Statement stm2 = conn.getConnection().createStatement();
		Statement stm3 = conn.getConnection().createStatement();
		
		ResultSet setProduce = stm2.executeQuery(ProduceVaild);
		ResultSet setOrders = stm3.executeQuery(Orders);
		
		//processing the lists for display
		
		while(setProduce.next()) {
			produceList.add(new Produce(setProduce.getInt("produce_id"),setProduce.getInt("farmer_id"),setProduce.getString("produce_name"),setProduce.getDouble("price"),
					setProduce.getLong("quantity"),setProduce.getString("delivery_options")));
		}
		
		while(setOrders.next()) {
			orderList.add(new Orders(setOrders.getInt("order_id"),setOrders.getInt("retailer_id"),setOrders.getInt("produce_id"),setOrders.getLong("quantity_ordered"),setOrders.getDouble("total_price"),
					Status.valueOf(setOrders.getString("status").toUpperCase()), Payment_Status.valueOf(setOrders.getString("payment_status").toUpperCase()) ));
		}
		
		
		
	}

}
