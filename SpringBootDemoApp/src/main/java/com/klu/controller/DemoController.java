package com.klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class DemoController {
	@GetMapping("/hello")
	public String sayHello() {
		return "This is spring boot demo application";
	}
	@GetMapping("/Bye")
	public String sayBye() {
		return "Have a Good Day";
	}

}
