package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.LeaveApplication;

@Repository
public interface LeaveRepo extends JpaRepository<LeaveApplication, Integer>{
	
	public List<LeaveApplication>findByEmployeeId(int id);

}
