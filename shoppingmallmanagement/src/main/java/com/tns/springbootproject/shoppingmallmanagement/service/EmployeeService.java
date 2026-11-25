package com.tns.springbootproject.shoppingmallmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tns.springbootproject.shoppingmallmanagement.entity.Employee;
import com.tns.springbootproject.shoppingmallmanagement.repository.Employee_Repo;

@Service

public class EmployeeService {
	
	//create,retrieve,update,delete
	
	@Autowired
	public Employee_Repo erepo;
	
	//creating
	public Employee addEmployee(Employee emp) {
		return erepo.save(emp);
	}
	
	//retrieving
	public List<Employee> getEmployee(){
		return erepo.findAll();
	}
	
	//updating
	public Employee updateEmployee(Employee emp) {
	    return erepo.save(emp);  
	}

	  
	//deleting
	public void deleteEmployee(int eid){
		erepo.deleteById(eid);
		
	}
    
}
