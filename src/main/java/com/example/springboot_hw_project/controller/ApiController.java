package com.example.springboot_hw_project.controller;

import com.example.springboot_hw_project.domain.Saludo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/**
 * @RestController combina @Controller y @ResponseBody, y no es compatible con Template Engines como Thymeleaf
 * Todos los métodos retornan datos directamente (JSON, XML, texto) en lugar de vistas HTML
 */
@RestController
public class ApiController {

    // GET http://localhost:8080/hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello World desde Spring Boot!";
    }

    // GET http://localhost:8080/hello/randy
    @GetMapping("/hello/{nombre}")
    public String helloNombre(@PathVariable String nombre) {
        return "¡Hola, " + nombre + " desde Spring Boot!";
    }

    // GET http://localhost:8080/saludar?nombre=randy
    @GetMapping("/salute")
    public Saludo saludar(@RequestParam(defaultValue = "Mundo") String nombre) {
        return new Saludo("Hola, " + nombre + "!");
    }
}