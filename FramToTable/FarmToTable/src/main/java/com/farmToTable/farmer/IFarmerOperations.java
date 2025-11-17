package com.farmToTable.farmer;

import java.sql.SQLException;

import com.farmToTable.utilities.SingletonConnection;

public interface IFarmerOperations {
//	System.out.println("Enter produce name");
//	String produceName =input.nextLine();
//	System.out.println("Enter price");
//	double price =Double.parseDouble(input.nextLine()) ;
//	System.out.println("Enter quantity");
//	long quantity = Long.parseLong(input.nextLine());
//	System.out.println("Enter delivery options");
//	String deliveryOps = input.nextLine();

	void addProduce(SingletonConnection conn, String produceName, double price, long quantity, String deliveryOps, int farmerID)throws SQLException;
//	
//	System.out.println("Enter Produce No.");
//	int produceNo = Integer.parseInt(input.nextLine());
//	System.out.println("Update produce name");
//	String produceName =input.nextLine();
//	System.out.println("Update price");
//	double price = Double.parseDouble(input.nextLine());;
//	System.out.println("Update quantity");
//	long quantity = Long.parseLong(input.nextLine());
//	System.out.println("Update delivery options");
//	String deliveryOps = input.nextLine();

	
	void editProduce(SingletonConnection conn, int produceID, String produceName, double price, long quantity, String deliveryOps, int farmerID)throws SQLException;
	
//	System.out.println("Enter produce No.");
//	int produce_no= Integer.parseInt(input.nextLine());
//	
	
	void deleteProduce(SingletonConnection conn, int produceID, int farmerID)throws SQLException;
}
