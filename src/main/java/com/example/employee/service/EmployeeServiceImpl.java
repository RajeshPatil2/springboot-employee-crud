package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.exception.custom.EmployeeNotFoundException;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee saveSingleEmployee(Employee emp) {
		return repository.save(emp);
	}

	@Override
	public List<Employee> saveAllEmployee(List<Employee> list) {

		return repository.saveAll(list);
	}

	@Override
	public Employee getEmployeeById(Long id) {

		return repository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
	}

	@Override
	public List<Employee> getAllEmployee() {

		return repository.findAll();
	}

	@Override
	public Employee updateSingleEmployee(Long id, Employee emp) {

		Employee existing = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee Not Found with id: " + id));

		existing.setName(emp.getName());
		existing.setEmail(emp.getEmail());
		existing.setSalary(emp.getSalary());

		return repository.save(existing);

	}

	@Override
	public List<Employee> updateAllEmployee(List<Employee> list) {

		return repository.saveAll(list);
	}

	@Override
	public void deleteEmployeeById(Long id) {

		if (!repository.existsById(id)) {
			throw new RuntimeException("Employee not found with id: " + id);
		}

		repository.deleteById(id);
	}
}
