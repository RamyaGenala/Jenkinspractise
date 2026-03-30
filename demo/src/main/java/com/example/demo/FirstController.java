package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Ramya")
public class FirstController {
	
	@GetMapping("/getName")
	public String getName() {
		
		return "hello Ramya";
	}
	
	
	

}
