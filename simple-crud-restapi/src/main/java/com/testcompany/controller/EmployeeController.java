package com.testcompany.controller;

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

import com.testcompany.entity.Employee;
import com.testcompany.service.EmployeeService;

@RestController
@RequestMapping("/employee-details")
public class EmployeeController {
	
	private EmployeeService employeeService;

	@Autowired
	public void setEmployeeService(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	
	@PostMapping
	public Employee saveEmployees(@RequestBody Employee Employee) {
		return employeeService.saveEmployeeDetails(Employee);
		
	}
	
	@GetMapping
	public List<Employee> viewAllEmployee(@RequestBody Employee Employee){
		return employeeService.showAllEmployee();
	}
	
	@PutMapping("/{id}")
	public Employee modifyEmployeById(@PathVariable Long id,@RequestBody Employee employee) {
		// picked id from getEmployeeByid pickEmployeeById reused
		employeeService.pickEmployeeById(id);
		//set that id to employee object 
		employee.setId(id);
		return employeeService.saveEmployeeDetails(employee);
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteemployee(@PathVariable Long id) {
		employeeService.deleteEmployeeById(id);
	}
	@GetMapping("/search/{name}")
	public List<Employee> getByEmployeeName(@PathVariable String name) {
		return employeeService.pickEmployeeByName(name);
	}
}
