package com.senac.correios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class CorreiosApplication {

	public static void main(String[] args) {
		SpringApplication.run(CorreiosApplication.class, args);
	}

}
