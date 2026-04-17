package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Application {

	@GetMapping("/hi")
	String hello() {
		return "Hello World";
	}
	
	
}
//request param or query param, path varaible , request body