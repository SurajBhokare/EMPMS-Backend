package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.LeaveApplication;
import com.repository.LeaveRepo;

@Service
public class LeaveServ {
	
	@Autowired
	LeaveRepo lr;
	
	public String applyLeav(LeaveApplication leave) {
		leave.setStatus("PENDING");
		lr.save(leave);
		return"You applied for leave successfully";
	}
	
	public List<LeaveApplication> AllLeaves (){
		return lr.findAll();
	}
	
	public String cancelLeave(int id) {
		lr.deleteById(id);
		return "Your leave is cancel..";
	}
	
	public String updateLeave(int id, LeaveApplication newLeave) {
		LeaveApplication oldLeav = lr.findById(id).orElse(null);
		if(oldLeav == null) {
			return"envalid id..";
		}
		if(newLeave.getEmployeeName()== null && 
				newLeave.getFromDate() == null && newLeave.getToDate()== null && newLeave.getReason()== null) 
		{
			return "NO new Data provide for update Leave.";
		}
		
		if(newLeave.getEmployeeName()!= null) {
			oldLeav.setEmployeeName(newLeave.getEmployeeName());
		}
		
		if(newLeave.getFromDate()!= null) {
			oldLeav.setFromDate(newLeave.getFromDate());
		}
	
		if(newLeave.getToDate()!= null) {
			oldLeav.setToDate(newLeave.getToDate());
		}
		if(newLeave.getReason()!= null) {
			oldLeav.setReason(newLeave.getReason());
		}
		oldLeav.setStatus("PENDING");
		lr.save(oldLeav);
		return"Leave is updated.";
	}
	
	public List<LeaveApplication> getLeaveByEmployeeId(int empid){
		return lr.findByEmployeeId(empid);
	}
	
	public String updateLeaveStatus(int id,String action)   // only Admin can do it..
	{
		LeaveApplication oldLeave = lr.findById(id).orElse(null);
		if(oldLeave != null) {
			oldLeave.setStatus(action);
			lr.save(oldLeave);
			return"Leave status is updated to "+action;
		}
		return "error";
	}
	
	public LeaveApplication GetleveById (int id) {
		return lr.findById(id).orElse(null);
	}
	
	
	

}
