package com.example.springboot_hw_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication es una anotación compuesta que incluye:
 * 		@Configuration: Indica que la clase contiene configuraciones de beans
 * 		@EnableAutoConfiguration: Habilita la auto-configuración de Spring Boot
 * 		@ComponentScan: Escanea componentes en el paquete actual y subpaquetes
 */
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
