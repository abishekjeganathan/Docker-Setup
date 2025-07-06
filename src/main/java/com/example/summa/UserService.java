package com.example.summa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired
	UserRepository repository;
	public UserService() {
		// TODO Auto-generated constructor stub
	}
	public UserService(UserRepository repository) {
		
		this.repository = repository;
	}
	
	public String addUser (UserEntity entity ) {
		
		repository.save(entity);
		
		
		
		return "susseccfull added";
		
	}
	
	List<UserEntity> getall(){
	return	repository.findAll();
			
	}
	
	

}
