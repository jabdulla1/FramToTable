package com.farmToTable.farmer;

import java.util.List;

import com.farmToTable.models.Produce;

public class FarmerViewImpl implements IFarmerView{

	public void getView(List<Produce> produceList) {
		// TODO Auto-generated method stub
		
		//displaying the farmer's produce
		System.out.println("-----------------------------------------------------------------------------------");
		System.out.println("No. |Produce Name        | Price    | Quantity   | Delivery Options     |");
		for(int x =0; x< produceList.size(); x++) {
			System.out.println(produceList.get(x).getProduce_id() +"     "+ produceList.get(x).getProduce_name()+" \t\t $"+String.format("%.2f", produceList.get(x).getPrice())+" \t\t"+produceList.get(x).getQuanity()+ " \t\t"+produceList.get(x).getDelivery_options());
		}
		System.out.println("-----------------------------------------------------------------------------------");

	}

}
