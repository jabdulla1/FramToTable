package com.farmToTable.consumer;

import java.util.List;

import com.farmToTable.models.DeliveryJoinOrders;
import com.farmToTable.models.Users;

public class ConsumerVeiwImpl implements IConsumerView{

	
	public void getView(List<DeliveryJoinOrders> deliveryJoinOrders) {
		// TODO Auto-generated method stub
		//displaying the List data
		
		System.out.println("------------------------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t\t Delivery");
		System.out.println("Delivery ID|Order ID. |Produce ID|Retailer| Quantity Ordered  | Delivery Stauts|     Tracking Number    | Current Location");
		for(int x= 0; x< deliveryJoinOrders.size(); x++) {
			System.out.println(deliveryJoinOrders.get(x).getDelivery_id()+"\t\t"+deliveryJoinOrders.get(x).getOrder_id()+"\t\t"+deliveryJoinOrders.get(x).getProduce_id()+"\t\t"+deliveryJoinOrders.get(x).getRetailer_id()+deliveryJoinOrders.get(x).getQuantity_ordered()
					+"\t\t"+deliveryJoinOrders.get(x).getDelivery_status()+"\t\t"+deliveryJoinOrders.get(x).getTracking_number()+"\t\t"+deliveryJoinOrders.get(x).getCurrent_loction());
		}
		System.out.println("------------------------------------------------------------------------------------------------------------------------------");
	
	}

}
