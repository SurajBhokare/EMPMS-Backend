package com.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int empid;
	String firstname;
	String lastname;
	String department;
	double salary;
	String email;
	long contactno;
	LocalDate joiningdate;
	LocalDate dob;
	String designation;
	int exp;
	String gender;
	String address;
	String status;  // active-inactive
	String profile;
	String reportingmanager;
	
	public Employee() 
	{
		super();
	}

	public Employee(int empid, String firstname, String lastname, String department, double salary, String email,
			long contactno, LocalDate joiningdate, LocalDate dob, String designation, int exp, String gender,
			String address, String status, String profile, String reportingmanager) 
	{
		super();
		this.empid = empid;
		this.firstname = firstname;
		this.lastname = lastname;
		this.department = department;
		this.salary = salary;
		this.email = email;
		this.contactno = contactno;
		this.joiningdate = joiningdate;
		this.dob = dob;
		this.designation = designation;
		this.exp = exp;
		this.gender = gender;
		this.address = address;
		this.status = status;
		this.profile = profile;
		this.reportingmanager = reportingmanager;
	}

	public int getEmpid()
	{
		return empid;
	}

	public void setEmpid(int empid) 
	{
		this.empid = empid;
	}

	public String getFirstname() 
	{
		return firstname;
	}

	public void setFirstname(String firstname)
	{
		this.firstname = firstname;
	}

	public String getLastname()
	{
		return lastname;
	}

	public void setLastname(String lastname)
	{
		this.lastname = lastname;
	}

	public String getDepartment() 
	{
		return department;
	}

	public void setDepartment(String department) 
	{
		this.department = department;
	}

	public double getSalary()
	{
		return salary;
	}

	public void setSalary(double salary)
	{
		this.salary = salary;
	}

	public String getEmail() 
	{
		return email;
	}

	public void setEmail(String email) 
	{
		this.email = email;
	}

	public long getContactno()
	{
		return contactno;
	}

	public void setContactno(long contactno) 
	{
		this.contactno = contactno;
	}

	public LocalDate getJoiningdate()
	{
		return joiningdate;
	}

	public void setJoiningdate(LocalDate joiningdate) 
	{
		this.joiningdate = joiningdate;
	}

	public LocalDate getDob()
	{
		return dob;
	}

	public void setDob(LocalDate dob) 
	{
		this.dob = dob;
	}

	public String getDesignation() 
	{
		return designation;
	}

	public void setDesignation(String designation)
	{
		this.designation = designation;
	}

	public int getExp()
	{
		return exp;
	}

	public void setExp(int exp) 
	{
		this.exp = exp;
	}

	public String getGender()
	{
		return gender;
	}

	public void setGender(String gender)
	{
		this.gender = gender;
	}

	public String getAddress()
	{
		return address;
	}

	public void setAddress(String address) 
	{
		this.address = address;
	}

	public String getStatus() 
	{
		return status;
	}

	public void setStatus(String status) 
	{
		this.status = status;
	}

	public String getProfile()
	{
		return profile;
	}

	public void setProfile(String profile)
	{
		this.profile = profile;
	}

	public String getReportingmanager()
	{
		return reportingmanager;
	}

	public void setReportingmanager(String reportingmanager) 
	{
		this.reportingmanager = reportingmanager;
	}
	
	
}	