package com.tns.springbootproject.shoppingmallmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tns.springbootproject.shoppingmallmanagement.entity.Employee;

public interface Employee_Repo extends JpaRepository<Employee,Integer>{

}
