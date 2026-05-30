package com.vcube.ems.service;

import java.util.List;

import com.vcube.ems.model.Employee;

public interface EmployeeService {

	
	Employee saveEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee  getEmployeeById(Long id);
	
	void deleteEmployee(Long id);
}
