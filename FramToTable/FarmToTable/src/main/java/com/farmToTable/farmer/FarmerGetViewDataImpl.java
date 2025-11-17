package com.farmToTable.farmer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.farmToTable.models.Produce;
import com.farmToTable.utilities.SingletonConnection;

public class FarmerGetViewDataImpl implements IFarmerGetViewData{

	public List<Produce> getViewData(SingletonConnection conn, int farmerID) throws SQLException {
		// TODO Auto-generated method stub
		
		String use = "use farmtotable";
		Statement stm = conn.getConnection().createStatement(); 
		stm.execute(use);
		
		//getting all of farmer's produce
		List<Produce> produceList = new ArrayList<Produce>();
		
		String ProduceVaildPortal="select * from Produce where farmer_id  = '"+ farmerID+"'";
		
		ResultSet setProducePortal = stm.executeQuery(ProduceVaildPortal);
	//converting the Resultset to List for processing
		while(setProducePortal.next()) {
			produceList.add(new Produce(setProducePortal.getInt("produce_id"),setProducePortal.getInt("farmer_id"),setProducePortal.getString("produce_name"),setProducePortal.getDouble("price"),
					setProducePortal.getLong("quantity"),setProducePortal.getString("delivery_options")));
		}
		
		
		return produceList;
	}

}
