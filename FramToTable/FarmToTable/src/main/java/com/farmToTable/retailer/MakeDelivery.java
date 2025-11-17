package com.farmToTable.retailer;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import com.farmToTable.models.Payment_Status;
import com.farmToTable.models.Status;
import com.farmToTable.utilities.SingletonConnection;

public class MakeDelivery implements ImakeDelivery{

	//function used to make tracking order number
	private String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            result.append(chars.charAt(random.nextInt(chars.length())));
        }

        return result.toString();
    }
	
	
	public void MakeDelivery(SingletonConnection conn, int retailerID, int produceID, long quantity, double totalCost,
			String status, String payment_status, String currentLoc) throws SQLException {
		// TODO Auto-generated method stub
		
		String use = "use farmtotable";
		Statement stm = conn.getConnection().createStatement(); 
		stm.execute(use);
		
		//getting the order id for the delivery
		String orderIDQ ="select order_id from Orders where retailer_id= ? AND produce_id= ? AND quantity_ordered= ? AND total_price= ? AND status= ? AND payment_status= ? ";
		PreparedStatement oID = conn.getConnection().prepareStatement(orderIDQ);
		
		oID.setInt(1,retailerID);
		oID.setInt(2,produceID);
		oID.setLong(3,quantity);
		oID.setDouble(4,totalCost);
		oID.setString(5,status);
		oID.setString(6,payment_status);
		
		ResultSet rsO = oID.executeQuery();
		int orderID=0;
		boolean setTrue2 = false;
		if(rsO.next())
			setTrue2=true;
		
		if(setTrue2&&rsO.getInt("order_id")!=0) {
			System.out.println("Order Found");
			orderID = rsO.getInt("order_id");
		}
		//inserting the delivery
		String insertD ="insert into Delivery (order_id, delivery_status, tracking_number, current_location) \r\n"
				+ "values(?, ?, ?, ?)";
		
		
		PreparedStatement psD = conn.getConnection().prepareStatement(insertD);
		psD.setInt(1, orderID);
		psD.setString(2, status);
		psD.setString(3,generateRandomString(14));
		psD.setString(4, currentLoc);

		int count =psD.executeUpdate();
		
		if(count >0) {
		
			System.out.println("Delivery Made");
	
		}
		else {
			System.out.println("Delivery Not Made");
		}
		
		
	}

}
