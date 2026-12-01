package com.company.controller;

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

import com.company.entity.Employee;
import com.company.service.EmployeeService;

@RestController
@RequestMapping("/employeedetails")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping
	public List<Employee> ShowEmployees() {
		return employeeService.showAllEmployees();
		
	}
	
	@PostMapping
	public Employee saveEmployees(@RequestBody Employee employee) {
		return employeeService.saveEmployee(employee);
		
	}
	
	@GetMapping("/{id}")
	public Employee viewEmployeeById(@PathVariable Long id) {
		return employeeService.showEmployeeById(id);
		
	}
	
	@PutMapping("/update/{id}")//update throw controller reuse
	public Employee modifyEmployeeByIds(@PathVariable Long id,@RequestBody Employee employee) {
		employeeService.showEmployeeById(id);
		employee.setId(id);
		return employeeService.saveEmployee(employee);
	}
	
	@PutMapping("/{id}")//update thorw service layer
	public Employee modifyEmployeeById(@PathVariable Long id,@RequestBody Employee employee) {
		return employeeService.ModifyEmployeeById(id, employee);
	}
	
	@DeleteMapping("/{id}")
	public Employee delteEmploye(@PathVariable Long id) {
		return employeeService.deleteEmployeeById(id);
	}

}
