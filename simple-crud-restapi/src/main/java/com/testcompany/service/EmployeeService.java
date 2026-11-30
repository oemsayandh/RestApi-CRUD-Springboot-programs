package com.testcompany.service;

import java.util.List;

import com.testcompany.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployeeDetails(Employee employee);
	
	public List<Employee> showAllEmployee();
	
	public Employee pickEmployeeById(long id);
	
	public List<Employee> pickEmployeeByName(String name);
	
	public Employee deleteEmployeeById(Long id);


}
