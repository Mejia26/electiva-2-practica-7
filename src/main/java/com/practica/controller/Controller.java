package com.practica.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	@GetMapping("/")
    public String hello() {
        return "Hola Mundo, la app está corriendo y conectada a MySQL";
    }
}
