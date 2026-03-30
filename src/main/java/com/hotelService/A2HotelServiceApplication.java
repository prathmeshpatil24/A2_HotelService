package com.hotelService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class A2HotelServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(A2HotelServiceApplication.class, args);
        System.out.println("Hotel service Up");
	}

}
