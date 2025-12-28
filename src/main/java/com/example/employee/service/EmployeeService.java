package com.example.employee.service;

import java.util.List;

import com.example.employee.entity.Employee;

public interface EmployeeService {

	Employee saveSingleEmployee(Employee emp);

	List<Employee> saveAllEmployee(List<Employee> list);

	Employee getEmployeeById(Long id);

	List<Employee> getAllEmployee();

	Employee updateSingleEmployee(Long id, Employee emp);

	List<Employee> updateAllEmployee(List<Employee> list);
	
	void deleteEmployeeById(Long id);
}
