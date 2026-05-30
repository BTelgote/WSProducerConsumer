package com.cjc.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class WsConsumeApplication {

	public static void main(String[] args) {
		System.out.println("Consume");
		SpringApplication.run(WsConsumeApplication.class, args);
	}

	@Bean
	public RestTemplate rt()
	{
		RestTemplate rst=new RestTemplate();
		return rst;
	}
	
}
