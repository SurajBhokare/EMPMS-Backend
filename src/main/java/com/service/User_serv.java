package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.UserDto;
import com.entity.User;
import com.repository.User_repo;

@Service
public class User_serv {
	
	@Autowired
	User_repo ure;
	
	// checking existing user name 
	public String Registration(User u) 
	{
		User old = ure.findByUsername(u.getUsername());
		if(old == null)
		{
			ure.save(u);
			return "User registration sucessfully..";
		}
		else {
			return"Please enter another UserName";
		}
	}
	
	public User login(UserDto dto) 
	{
		 User old = ure.findByUsername(dto.getUsername());
		 if(old != null)
		 {
			 if(old.getPassword().equals(dto.getPassword())) 
			 {
				 return old;
			 }
		 }
		 return null;
	}
	

}
