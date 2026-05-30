package com.vcube.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.ems.model.Employee;
import com.vcube.ems.service.EmployeeService;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/")
	public String viewHomePage(Model model) {

		model.addAttribute("employee", new Employee());
		model.addAttribute("employees", employeeService.getAllEmployees());
		return "employee-form";

	}

	@PostMapping("/saveEmployee")
	public String saveEmployee(Employee employee) {

		employeeService.saveEmployee(employee);

		return "redirect:/";
	}

	@GetMapping("/editEmployee/{id}")
	public String editEmployee(@PathVariable Long id, Model model) {

		Employee employee = employeeService.getEmployeeById(id);

		model.addAttribute("employee", employee);


		model.addAttribute("employees", employeeService.getAllEmployees());

		return "employee-form";
	}

	@GetMapping("/deleteEmployee/{id}")
	public String deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return "redirect:/";
	}

	
}
