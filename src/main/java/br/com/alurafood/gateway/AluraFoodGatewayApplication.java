package br.com.alurafood.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class AluraFoodGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(AluraFoodGatewayApplication.class, args);
	}

}
