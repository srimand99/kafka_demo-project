package com.Sri.Kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class KafkaDemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationcontext =  SpringApplication.run(KafkaDemoApplication.class, args);
		System.out.println("context created");
	}

}
 