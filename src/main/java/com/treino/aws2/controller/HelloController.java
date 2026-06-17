package com.treino.aws2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
	@GetMapping("/teste")
	public String helloMessage() {
		return "Aula5 docker";
	}

}
