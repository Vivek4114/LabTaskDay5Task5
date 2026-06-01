package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.RoomBillCalculator;

public class DisplayTotalBill {
	public static void main(String[] args) {
		ApplicationContext ctx  = new AnnotationConfigApplicationContext(AppConfig.class);
		RoomBillCalculator bean = ctx.getBean(RoomBillCalculator.class);
		double amount = bean.calculateTotalBill();
		System.out.println(" Room Rent  Amount is : " + amount );
		
	}

}
