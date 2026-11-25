package com.tns.springbootproject.shoppingmallmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.tns.springbootproject.shoppingmallmanagement.entity.Employee;
import com.tns.springbootproject.shoppingmallmanagement.service.EmployeeService;

@RestController

public class EmployeeController {
	
	@Autowired
	public EmployeeService eser;
	
	//creating
	@PostMapping("/addemp")
    public Employee addemp(@RequestBody Employee emp) {
		return eser.addEmployee(emp);
	}
	
	//retrieving
		@GetMapping("/getemp")
	    public List<Employee> getemp() {
			return eser.getEmployee();
		}
		
		//updating
		@PutMapping("/updateemp")
		public Employee updateEmployee(@RequestBody Employee emp) {
		    return eser.updateEmployee(emp);
		}

		
		//deleting
		         @DeleteMapping("/deleteemp/{eid}")
		    	 public void deleteEmployee(@PathVariable int eid){
		        	  eser.deleteEmployee(eid);
		    		 
		    	 }
			
		}
	
	
	 

