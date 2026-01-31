package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.entity.LeaveApplication;
import com.service.LeaveServ;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;




@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class LeaveController {
	
	@Autowired
	LeaveServ ls;
	
	@PostMapping("apply")
	public String AddLeave(@RequestBody LeaveApplication entity) {
		
		return ls.applyLeav(entity);
	}
	
	@DeleteMapping("cancel/{id}")
	public String cancleLeave(@PathVariable int id) {
		return ls.cancelLeave(id);
	}
	
	@PutMapping("updateL/{id}")
	public String updateLeave(@PathVariable int id, @RequestBody LeaveApplication entity) 
	{
		return ls.updateLeave(id, entity);
	}
	
	@PutMapping("status/{id}/{status}")
	public String updateStatus (@PathVariable int id, @PathVariable String status )
	{
		return ls.updateLeaveStatus(id, status); //http://localhost:8080/status/1?status=REAJECT
	}
	
	@GetMapping("leavesById/{empid}")
	public List<LeaveApplication> LeaveStatus (@PathVariable int empid) {
		return ls.getLeaveByEmployeeId(empid);  //http://localhost:8080/status/1
	}
	
	@GetMapping("allLeaves")
	public List<LeaveApplication> ShowAllLeaves() {
		return ls.AllLeaves();
	}
	
	@GetMapping("findL/{id}")
	public LeaveApplication findLeaveById(@PathVariable int id) {
		return ls.GetleveById(id);
	}
	
	
	
	

}
