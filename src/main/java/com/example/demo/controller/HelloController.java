package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //json형태로 반환
@RequestMapping("/api/hello")
public class HelloController {
	
	@GetMapping("/welcome")
	public String hello2() {
		System.out.println(">>>>>>>> hello() call!!!!!!");
		return "hello spring & vue";
	}
	
	@PostMapping("/welcome")
	public String hello() {
		System.out.println(">>>>>>>> hello() call!!!!!!");
		return "hello spring & vue";
	}
	
	@GetMapping("/bye")
	public String bye2() {
		System.out.println(">>>>>>>> bye() call!!!!!!");
		return "bye spring & vue";
	}
	
	
	@PostMapping("/bye")
	public String bye() {
		System.out.println(">>>>>>>> bye() call!!!!!!");
		return "bye spring & vue";
	}	
}
