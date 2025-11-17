package com.farmToTable.retailer;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.farmToTable.models.Payment_Status;
import com.farmToTable.models.Status;
import com.farmToTable.utilities.SingletonConnection;

public class MakeOrder implements ImakeOrder{

	public void makeOrder(SingletonConnection conn, int farmerID, int retailerID, int produceID, long quantity)
			throws SQLException {
		// TODO Auto-generated method stub
		
		String use = "use farmtotable";
		Statement stm = conn.getConnection().createStatement(); 
		stm.execute(use);
		//getting the available quantity the farmer has to sell 

		String insertO ="insert into Orders(retailer_id, produce_id, quantity_ordered, total_price, status, payment_status ) "
				+ "values(?,?,?,?,?,?)";
		
		String checkQ = "select * from Produce where farmer_id = ? and produce_id= ?";
		PreparedStatement qps = conn.getConnection().prepareStatement(checkQ);
		qps.setInt(1, farmerID);
		qps.setInt(2, produceID);
		ResultSet rsq =qps.executeQuery();
		rsq.next();
		
		//checking if the available quantity is enough 
		double price=0.0;
		long fquantity = rsq.getLong("quantity");
		
		 if(!rsq.getString("produce_name").isEmpty()) {
			if(quantity > fquantity) {
				System.out.println("Produce not available");
				
				return;
				
			}else {
				
				//updating the farmer's quantity 
				price = rsq.getDouble("price");
			
				PreparedStatement ps = conn.getConnection().prepareStatement(insertO);
				ps.setInt(1, retailerID );
				ps.setInt(2,produceID);
				ps.setLong(3,quantity);
				ps.setDouble(4, quantity*price);
				ps.setString(5,Status.PENDING.toString().toUpperCase());
				ps.setString(6, Payment_Status.PAID.toString().toUpperCase());
				
				ps.executeUpdate();
				
				String insertQ ="update Produce set quantity = ? where produce_id = ? ";
				
				long newquantity = fquantity - quantity;
				PreparedStatement qps2 = conn.getConnection().prepareStatement(insertQ);
				qps2.setLong(1, newquantity);
				qps2.setDouble(2, produceID);

				int count =qps2.executeUpdate();

				if(count >0) {
					System.out.println("order made");
					
					//////////////////////////////////////////////////
					//////////////////make delivery///////////////////
					ImakeDelivery makeDelivery = new MakeDelivery();
																		
					makeDelivery.MakeDelivery(conn, retailerID, produceID, quantity, quantity*price, Status.PENDING.toString().toUpperCase(), 
							Payment_Status.PAID.toString().toUpperCase(),"MD");
					
					
				}else {
					System.out.println("order not made");
				}											

			}
			
		}else {
			System.out.println("Produce not available");
			return;
		}
		
	}
	
}
