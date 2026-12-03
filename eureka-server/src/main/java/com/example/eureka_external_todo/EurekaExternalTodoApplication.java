package com.example.eureka_external_todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaExternalTodoApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaExternalTodoApplication.class, args);
	}

}
