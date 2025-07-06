package com.example.summa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UserController {
	@Autowired
	UserService  service;

	public UserController(UserService service) {
		
		this.service = service;
	}
	
	@PostMapping("/adduser")
	String addUser(@RequestBody UserEntity entity ) {
		
		
		return service.addUser(entity);
		
	}
	@GetMapping("/getuserget")
	
	List<UserEntity> getall(){
		return service.getall();
		
	}
	

}
