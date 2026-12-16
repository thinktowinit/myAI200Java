package com.example.myAI200Java.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController {

	@GetMapping("/status")
	public String chat() {

		return "success--azure-container-app-2nd-revision";
	}

}
