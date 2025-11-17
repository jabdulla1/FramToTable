package com.farmToTable.consumer;

import java.util.List;

import com.farmToTable.models.DeliveryJoinOrders;
import com.farmToTable.models.Users;

public interface IConsumerView {
	
	void getView(List<DeliveryJoinOrders> deliveryJoinOrders);

}
