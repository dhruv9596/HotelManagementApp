package com.projects.hotelManagementApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HotelManagementAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelManagementAppApplication.class, args);
		System.out.println("Application Started..");

	}

}
