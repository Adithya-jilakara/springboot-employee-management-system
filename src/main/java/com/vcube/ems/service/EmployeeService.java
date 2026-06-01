package com.vcube.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.vcube.ems.model.Employee;

public interface EmployeeService {

	
	Employee saveEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee  getEmployeeById(Long id);
	
	void deleteEmployee(Long id);
	
	Page<Employee> findPaginated(int pageNo, int pageSize);
	
	List<Employee> searchEmployeesByName(String name);
	
	List<Employee> getAllEmployeesSorted(String field);
}
