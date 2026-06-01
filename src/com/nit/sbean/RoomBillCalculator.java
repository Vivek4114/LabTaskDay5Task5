package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoomBillCalculator {
	@Autowired
	RoomDetails roomDetails;

	public double calculateTotalBill() {
		 return roomDetails.numberOfDays * roomDetails.rentPerDay;
	}

}
