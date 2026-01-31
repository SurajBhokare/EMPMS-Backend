package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Employee;
import com.repository.EmployeeRepo;

@Service
public class EmployeeServ {
	@Autowired
	EmployeeRepo ere;
	
	// add new record..
	public String addemp(Employee e)
	{
		ere.save(e);
		return "Employee record added successfully";
	}
	
	//Show all records
	public List<Employee> findAllEmp()
	{
		return ere.findAll();
	}
	
	// show record according to id.
	public Employee findById(int id) 
	{
		return ere.findById(id).orElse(null);
	}
	
	// Delete records by Id...
	public String deleteEmployeeById(int id)
	{
		Employee oldemp =ere.findById(id).orElse(null);
		if(oldemp == null) {
			return "No record found for delete operation. Wrong employee Id";
		}else {
			ere.deleteById(id);
			return"Employee record deleted sucessfully..";
		}
		
	}
	
	//update record method..
	public String updateEmp(int id,Employee newEmp) 
	{
		Employee oldemp = ere.findById(id).orElse(null);
		if(oldemp == null)
		{
			return"Employee Id does not match with any record. Updation fail";
		}
		
		if(newEmp.getFirstname() == null && newEmp.getLastname() == null && newEmp.getEmail() == null && newEmp.getContactno() == 0
			&& newEmp.getAddress() == null && newEmp.getDepartment() == null && newEmp.getDesignation()== null && newEmp.getDob() == null
			&& newEmp.getExp()== 0 && newEmp.getGender() == null && newEmp.getJoiningdate()== null && newEmp.getProfile()== null
			&& newEmp.getSalary()== 0.0 && newEmp.getReportingmanager()== null && newEmp.getStatus()== null)
		{
			return "No new Data provid for update.";
		}
			if(newEmp.getFirstname()!= null) 
			{
				oldemp.setFirstname(newEmp.getFirstname());
			}
			
			if(newEmp.getLastname()!= null) 
			{
				oldemp.setLastname(newEmp.getLastname());
			}
			
			if(newEmp.getEmail()!= null) 
			{
				oldemp.setEmail(newEmp.getEmail());
			}
			
			if(newEmp.getContactno()!= 0) 
			{
				oldemp.setContactno(newEmp.getContactno());
			}
			
			if(newEmp.getAddress()!= null)
			{
				oldemp.setAddress(newEmp.getAddress());
			}
			
			if(newEmp.getDepartment()!= null)
			{
				oldemp.setDepartment(newEmp.getDepartment());
			}
			
			if(newEmp.getDesignation()!= null)
			{
				oldemp.setDesignation(newEmp.getDesignation());
			}
			
			if(newEmp.getDob() != null) 
			{
				oldemp.setDob(newEmp.getDob());
			}
			
			if(newEmp.getExp()!= 0)
			{
				oldemp.setExp(newEmp.getExp());
			}
			
			if(newEmp.getGender()!= null)
			{
				oldemp.setGender(newEmp.getGender());
			}
			
			if(newEmp.getJoiningdate()!= null) 
			{
				oldemp.setJoiningdate(newEmp.getJoiningdate());
			}
			
			if(newEmp.getProfile()!= null)
			{
				oldemp.setProfile(newEmp.getProfile());
			}
			
			if(newEmp.getSalary()!= 0) 
			{
				oldemp.setSalary(newEmp.getSalary());
			}
			
			if(newEmp.getReportingmanager()!= null) 
			{
				oldemp.setReportingmanager(newEmp.getReportingmanager());
			}
			
			if(newEmp.getStatus()!=null) 
			{
				oldemp.setStatus(newEmp.getStatus());
			}
			
			ere.save(oldemp);
			return "Employees Record updated successfully";		
	}
	
	//Derived methods..
	
	//find by first-name
	public List<Employee> findempbyfirstname(String firstname)
	{
		return ere.findByFirstname(firstname);
	}
	
	// find by last-name
	public List<Employee> findempbylastname(String lastname)
	{
		return ere.findByLastname(lastname);
	}
	
	// find by department 
	public List <Employee> findempbydepartment (String dep)
	{
		return ere.findByDepartment(dep);
	}
	
	// find by designation...
	public List <Employee> findempbydesignation(String designation)
	{
		return ere.findByDesignation(designation);
	}

}
