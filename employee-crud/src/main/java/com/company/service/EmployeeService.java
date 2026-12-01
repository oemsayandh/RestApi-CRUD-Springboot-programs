package com.company.service;

import java.util.List;

import com.company.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployee(Employee employee);
	
	public List<Employee> showAllEmployees();
	
	public Employee showEmployeeById(Long id);
	
	public Employee deleteEmployeeById(Long id);

	Employee ModifyEmployeeById(Long Id, Employee employee);
	

}
