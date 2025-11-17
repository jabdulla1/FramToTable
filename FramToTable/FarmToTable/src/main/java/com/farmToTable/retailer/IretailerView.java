package com.farmToTable.retailer;

import java.util.List;

import com.farmToTable.models.Orders;
import com.farmToTable.models.Produce;

public interface IretailerView {
	void getView(List<Produce> produce, List<Orders> orders);
}
