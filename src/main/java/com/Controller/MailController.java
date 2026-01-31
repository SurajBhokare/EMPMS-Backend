package com.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import com.entity.Employee;
import com.repository.EmployeeRepo;
import com.service.EmailService;

@RestController
@CrossOrigin(origins="*")
public class MailController {

	@Autowired
	private EmployeeRepo erepo;
	
	@Autowired
	private EmailService eservice;
	
	//	Get today's birthday employees lest
	@GetMapping("/birthday-employees")
	public List<Employee> getTodayBirthdayEmployees() {
	    LocalDate today = LocalDate.now();
	    int day = today.getDayOfMonth();
	    int month = today.getMonthValue();

	    return erepo.findEmployeeByBirthdayToday(month, day);
	}

	// send mail to them
	@GetMapping("/wish")
	public String sendBirthdayemailManually() {
	    LocalDate today = LocalDate.now();
	    int day = today.getDayOfMonth();
	    int month = today.getMonthValue();

	    List<Employee> employees = erepo.findEmployeeByBirthdayToday(month, day);

	    for (Employee emp : employees) {
	        if (emp.getEmail() != null && emp.getFirstname() != null) {
	            eservice.sendBirthdayEmail(emp.getEmail(), emp.getFirstname());
	        }
	    }
	    return "Birthday email sent successfully";
	}	
	
}