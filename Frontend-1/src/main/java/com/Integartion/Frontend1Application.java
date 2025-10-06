package com.Integartion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.Integartion"})
public class Frontend1Application {

	public static void main(String[] args) {
		SpringApplication.run(Frontend1Application.class, args);
		System.out.print("Leena");
	}

}
