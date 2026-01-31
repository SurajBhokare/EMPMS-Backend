package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Employee;
import com.service.EmployeeServ;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class EmpController {
	@Autowired
	EmployeeServ ese;
	
	@PostMapping("addemp")
	public String AddEmployee (@RequestBody Employee emp) {
		
		return ese.addemp(emp);
	}
	
	@GetMapping("allemp")
	public List<Employee> ShoAllEmployee () {
		return ese.findAllEmp();
	}
	
	@GetMapping("shoemp")
	public Employee findEmpById(@RequestParam int id) {
		return ese.findById(id);
	}
	
	@DeleteMapping("delemp/{id}")
	public String DeleteEmpById (@PathVariable int id)
	{
		return ese.deleteEmployeeById(id);
	}

	
	@PutMapping("upemp/{id}")
	public String updateEmpById (@PathVariable int id, @RequestBody Employee emp) {

		return ese.updateEmp(id, emp);
	}
	
	// Derived methods..
	
	//show all by to firstName
	@GetMapping("allempbyfn")
	public List<Employee> findEmpByFirstName (@RequestParam String fname)
	{
		return ese.findempbyfirstname(fname);
	}
	
	// show all by lastName...
	@GetMapping("allempbyln")
	public List<Employee> findEmpByLastName (@RequestParam String lastname) 
	{
		return ese.findempbylastname(lastname);
	}
	
	// show all according to Departments...
	@GetMapping("allempbydep")
	public List<Employee> findEmpByDepartment (@RequestParam String dep) 
	{
		return ese.findempbydepartment(dep);
	}
	
	// show all according to Designation...
	@GetMapping("allempbydg")
	public List<Employee> findEmpByDesignation (@RequestParam String deg) 
	{
		return ese.findempbydesignation(deg);
	}
	
	
	

}
