package com.example.user_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserServiceApplication {

	public static void main(String[] args) {
		System.setProperty("user.timezone", "Asia/HoChiMinh");
        SpringApplication.run(UserServiceApplication.class, args);
	}

}
