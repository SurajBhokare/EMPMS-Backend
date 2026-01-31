package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dto.UserDto;
import com.entity.User;
import com.service.User_serv;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class UserController {
	@Autowired
	User_serv use;
	
	@PostMapping("/register")
	public String Registrationuser(@RequestBody User u) {
		return use.Registration(u);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> Login (@RequestBody UserDto dto)
	{
		if(dto.getUsername().equals("admin") && dto.getPassword().equals("admin")) 
		{
			User adminuser =  new User ();
			adminuser.setUsername("admin");
			adminuser.setPassword("admin");
			adminuser.setRole("admin");
			return ResponseEntity.ok(adminuser);
		}
		else {
		User old = use.login(dto);
		if(old != null)
		{
			return ResponseEntity.ok(old);
		}else {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body("Invalid username or Password");
		}
		}
	}
	
	

}
