package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.User;

@Repository
public interface User_repo extends JpaRepository<User, Integer> {
	
	public User findByUsername(String un); // for unique user Name

	

}
