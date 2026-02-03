package com.example.springboot_hw_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RestController;

/**
 * @Controller Sí es compatible con Thymeleaf, en este caso se prefiere para servir la plantilla index.html
 */
@Controller
public class WebController {
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
