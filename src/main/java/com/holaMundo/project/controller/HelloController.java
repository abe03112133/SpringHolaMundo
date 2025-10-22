package com.holaMundo.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Hola Mundo  \n\n  Esto es para la calse de Java Avanzado!!!";
    }

}