package com.transporte.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner probarMongoDB(MongoTemplate mongoTemplate) {
		return args -> {
			System.out.println("================================");
			System.out.println("¡CONEXIÓN A MONGODB EXITOSA!");
			System.out.println("Base de datos: " +
					mongoTemplate.getDb().getName());
			System.out.println("================================");
		};
	}
}