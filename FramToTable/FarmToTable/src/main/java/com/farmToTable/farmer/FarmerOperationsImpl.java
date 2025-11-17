package com.farmToTable.farmer;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.farmToTable.utilities.SingletonConnection;

public class FarmerOperationsImpl implements IFarmerOperations{

	public void addProduce(SingletonConnection conn, String produceName, double price, long quantity, String deliveryOps, int farmerID)
			throws SQLException {
		// TODO Auto-generated method stub
		
		//inserting into the produce table of farmer's produce
		String insert ="insert into Produce (produce_name, price, quantity, delivery_options, farmer_id) "
				+ "values(?,?,?,?,?)";
		
		PreparedStatement ps = conn.getConnection().prepareStatement(insert);
		ps.setString(1, produceName);
		ps.setDouble(2, price);
		ps.setLong(3, quantity);
		ps.setString(4, deliveryOps);
		ps.setInt(5, farmerID);

		int count =ps.executeUpdate();
		
		if(count>0) {
			System.out.println("data inserted");
		}else {
			System.out.println("data not inserted");
		}
		
	}

	public void editProduce(SingletonConnection conn, int produceID, String produceName, double price, long quantity, String deliveryOps,
			int farmerID)throws SQLException {
		// TODO Auto-generated method stub
		
		//editing and updating the farmer's produce
		String insert ="update Produce set produce_name = ?,  price = ?, quantity = ?,  delivery_options = ? where farmer_id = ? and produce_id = ?";
		
		PreparedStatement ps = conn.getConnection().prepareStatement(insert);
		ps.setString(1, produceName);
		ps.setDouble(2, price);
		ps.setLong(3, quantity);
		ps.setString(4, deliveryOps);
		ps.setInt(5, farmerID);
		ps.setInt(6, produceID);

		int count =ps.executeUpdate();
		
		if(count>0) {
			System.out.println("data Updated");	
		}else {
			System.out.println("data incorrect");
		}
		
		
	}

	public void deleteProduce(SingletonConnection conn, int produceID, int farmerID)throws SQLException {
		// TODO Auto-generated method stub
		//deleting the farmer's produce
		String deleteP = "delete from Produce where produce_id = ? and farmer_id = ?;";
		
		PreparedStatement ps = conn.getConnection().prepareStatement(deleteP);
		ps.setInt(1, produceID);
		ps.setInt(2, farmerID);
		int count =ps.executeUpdate();
		
		if(count >0) {
			System.out.println("removed");
		}else {
			System.out.println("Invalid Input");
		}
		
	}

}
