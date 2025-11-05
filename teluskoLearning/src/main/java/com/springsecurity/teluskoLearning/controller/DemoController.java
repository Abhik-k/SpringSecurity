package com.springsecurity.teluskoLearning.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class DemoController {
	
	@GetMapping("/")
	public String getDefaultResponse(HttpServletRequest request) {
		return "Hello User --- "+request.getSession().getId();
	}
}
