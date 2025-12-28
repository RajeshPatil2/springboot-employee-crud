package com.example.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService service;

	// 1 POST - single Employee
	@PostMapping("/single")
	public Employee saveSingle(@Valid @RequestBody Employee emp) {
		return service.saveSingleEmployee(emp);
	}

	// 2 POST - multiple Employee Post
	@PostMapping("/all")
	public List<Employee> saveAll(@Valid @RequestBody List<Employee> list) {
		return service.saveAllEmployee(list);
	}

	// 3 GET - retrieve by id
	@GetMapping("/{id}")
	public Employee getById(@PathVariable Long id) {
		return service.getEmployeeById(id);
	}

	// 4 GET - all Employee
	@GetMapping
	public List<Employee> getAll() {
		return service.getAllEmployee();
	}

	// 5 PUT - update single
	@PutMapping("/{id}")
	public Employee updateSingle(@PathVariable Long id, @Valid @RequestBody Employee emp) {
		return service.updateSingleEmployee(id, emp);
	}

	// 6 PUT - update multiple Employee
	@PutMapping("/all")
	public List<Employee> updateAll(@RequestBody List<Employee> list) {
		return service.updateAllEmployee(list);
	}

	// 7 DELETE - single Employee
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteEmployeeById(id);
		return "Employee deleted successfully";
	}
}
