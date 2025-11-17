package com.farmToTable.retailer;

import java.sql.SQLException;
import java.util.List;

import com.farmToTable.models.Orders;
import com.farmToTable.models.Produce;
import com.farmToTable.utilities.SingletonConnection;

public interface IretailerGetViewData {
	public void getViewData(SingletonConnection conn, int id,  List<Produce> produceList, List<Orders> orderList)throws SQLException;
}
