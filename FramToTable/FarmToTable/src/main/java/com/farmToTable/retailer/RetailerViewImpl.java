package com.farmToTable.retailer;

import java.util.List;

import com.farmToTable.models.Orders;
import com.farmToTable.models.Produce;

public class RetailerViewImpl implements IretailerView{

	public void getView(List<Produce> produce, List<Orders> orders){
		//displaying the content in the lists
		
		System.out.println("-----------------------------------------------------------------------------------");
		System.out.println("No. |Produce Name        | Price    | Quantity   | Delivery Options     | Farmer ID");
		for(int x =0; x< produce.size(); x++) {
			System.out.println(produce.get(x).getProduce_id() +"     "+ produce.get(x).getProduce_name()+" \t\t $"+String.format("%.2f",produce.get(x).getPrice())+" \t\t"+produce.get(x).getQuanity()+ " \t\t"+
		produce.get(x).getDelivery_options()+" \t\t"+produce.get(x).getFarmer_id());
		}

		System.out.println("-----------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t Orders");
		System.out.println("Order No. |Produce ID| Quantity    | Total Price   | Stauts     ");
		for(int x= 0; x< orders.size(); x++) {
			System.out.println(orders.get(x).getOrder_id()+"\t\t"+orders.get(x).getProduce_id()+"\t\t"+orders.get(x).getQuantity_ordered()
					+"\t$"+String.format("%.2f", orders.get(x).getTotal_price()) +"\t\t"+orders.get(x).getStatus());
		}
		System.out.println("-----------------------------------------------------------------------------------");
	}

}
