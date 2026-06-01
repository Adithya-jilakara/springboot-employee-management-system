package com.vcube.ems.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.vcube.ems.exception.EmployeeNotFoundException;
import com.vcube.ems.model.Employee;
import com.vcube.ems.repository.EmployeeRepository;
import com.vcube.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee saveEmployee(Employee employee) {
		
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return  employeeRepository.findAll();
	}

	/* @Override
	public Employee getEmployeeById(Long id) {
		
		return employeeRepository.findById(id).get() ;
	} */
	
	@Override
	public Employee getEmployeeById(Long id) {

	    return employeeRepository.findById(id)
	            .orElseThrow(() ->
	                    new EmployeeNotFoundException(
	                            "Employee not found with id : " + id));
	}

	@Override
	public void deleteEmployee(Long id) {
		
		employeeRepository.deleteById(id);
		
	}

	@Override
	public Page<Employee> findPaginated(int pageNo, int pageSize) {

	    Pageable pageable = PageRequest.of(pageNo - 1, pageSize);

	    return employeeRepository.findAll(pageable);
	}
	
	@Override
	public List<Employee> searchEmployeesByName(String name) {
	    return employeeRepository.findByNameContainingIgnoreCase(name);
	}
	
	@Override
	public List<Employee> getAllEmployeesSorted(String field) {

	    return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, field));
	}

}
