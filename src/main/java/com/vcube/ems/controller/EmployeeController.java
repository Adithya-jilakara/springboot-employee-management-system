package com.vcube.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcube.ems.model.Employee;
import com.vcube.ems.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/")
	public String viewHomePage(Model model) {
		return findPaginated(1, model);
	}

	@GetMapping("/page/{pageNo}")
	public String findPaginated(@PathVariable int pageNo, Model model) {

		int pageSize = 5;

		Page<Employee> page = employeeService.findPaginated(pageNo, pageSize);
		List<Employee> employees = page.getContent();

		model.addAttribute("employee", new Employee());
		model.addAttribute("employees", employees);

		model.addAttribute("currentPage", pageNo);
		model.addAttribute("totalPages", page.getTotalPages());
		model.addAttribute("totalItems", page.getTotalElements());

		return "employee-form";
	}

	@PostMapping("/saveEmployee")
	public String saveEmployee(@Valid Employee employee, BindingResult result, Model model) {

		if (result.hasErrors()) {

			Page<Employee> page = employeeService.findPaginated(1, 5);

			model.addAttribute("employees", page.getContent());
			model.addAttribute("currentPage", 1);
			model.addAttribute("totalPages", page.getTotalPages());
			model.addAttribute("totalItems", page.getTotalElements());

			model.addAttribute("showForm", true);

			return "employee-form";
		}

		employeeService.saveEmployee(employee);

		return "redirect:/";
	}

	@GetMapping("/editEmployee/{id}")
	public String editEmployee(@PathVariable Long id, Model model) {

		Employee employee = employeeService.getEmployeeById(id);

		Page<Employee> page = employeeService.findPaginated(1, 5);

		model.addAttribute("employee", employee);
		model.addAttribute("employees", page.getContent());

		model.addAttribute("currentPage", 1);
		model.addAttribute("totalPages", page.getTotalPages());
		model.addAttribute("totalItems", page.getTotalElements());

		model.addAttribute("showForm", true);

		return "employee-form";
	}

	@GetMapping("/deleteEmployee/{id}")
	public String deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return "redirect:/";
	}

	@GetMapping("/search")
	public String searchEmployee(@RequestParam("keyword") String keyword, Model model) {

		List<Employee> employees = employeeService.searchEmployeesByName(keyword);

		model.addAttribute("employee", new Employee());
		model.addAttribute("employees", employees);
		model.addAttribute("keyword", keyword);

		model.addAttribute("currentPage", 1);
		model.addAttribute("totalPages", 1);
		model.addAttribute("totalItems", employees.size());

		return "employee-form";
	}

	@GetMapping("/sort/{field}")
	public String sortEmployees(@PathVariable String field, Model model) {

		List<Employee> employees = employeeService.getAllEmployeesSorted(field);

		model.addAttribute("employee", new Employee());
		model.addAttribute("employees", employees);

		model.addAttribute("currentPage", 1);
		model.addAttribute("totalPages", 1);
		model.addAttribute("totalItems", employees.size());

		return "employee-form";
	}
}