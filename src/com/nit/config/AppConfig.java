package com.nit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nit.sbean.RoomDetails;

@Configuration
@ComponentScan("com.nit.sbean")
public class AppConfig {
	
	@Bean("rd")
	public RoomDetails getInstace() {
		return new RoomDetails(4,1800);
	}
	
	
}
