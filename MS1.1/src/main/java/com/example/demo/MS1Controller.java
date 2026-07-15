package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ms1")
public class MS1Controller {
//	http://10.142.27.4:8001/ms1/add?a=10&b=20
	@GetMapping("/add")
	public String add(@RequestParam("a") int a, @RequestParam("b") int b) {
		return "MS1.1 - ADDITION: " + (a+b);
	}
}
