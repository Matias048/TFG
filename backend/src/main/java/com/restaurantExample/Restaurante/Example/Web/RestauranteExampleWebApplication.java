package com.restaurantExample.Restaurante.Example.Web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class RestauranteExampleWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestauranteExampleWebApplication.class, args);
	}

}
