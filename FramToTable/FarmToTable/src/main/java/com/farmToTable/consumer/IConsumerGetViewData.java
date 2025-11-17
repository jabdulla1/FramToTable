package com.farmToTable.consumer;

import java.sql.SQLException;
import java.util.List;

import com.farmToTable.models.DeliveryJoinOrders;
import com.farmToTable.utilities.SingletonConnection;

public interface IConsumerGetViewData {
	List<DeliveryJoinOrders> getViewData(SingletonConnection conn)throws SQLException;
}
