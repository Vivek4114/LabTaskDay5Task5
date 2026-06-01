package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;

public class RoomDetails {

	int numberOfDays;
	double rentPerDay;
	
	public RoomDetails(int numberOfDays, double rentPerDay) {
		this.numberOfDays = numberOfDays;
		this.rentPerDay = rentPerDay;
	}
	
	

}
