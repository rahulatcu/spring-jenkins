package com.example.spring_jenkins;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class SpringJenkinsApplication {

	static Logger logger = LoggerFactory.getLogger(SpringJenkinsApplication.class);

	@PostConstruct
	public void init() {
		logger.info("Application started successfully.");
	}
	public static void main(String[] args) {
		SpringApplication.run(SpringJenkinsApplication.class, args);
		logger.info("Spring Jenkins Application is running...");
	}

}
