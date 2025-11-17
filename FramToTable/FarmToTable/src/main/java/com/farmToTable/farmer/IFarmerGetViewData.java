package com.farmToTable.farmer;

import java.sql.SQLException;
import java.util.List;


import com.farmToTable.models.Produce;
import com.farmToTable.utilities.SingletonConnection;

public interface IFarmerGetViewData {
	List<Produce> getViewData(SingletonConnection conn, int farmerID)throws SQLException;
}
