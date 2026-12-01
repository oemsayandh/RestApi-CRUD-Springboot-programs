package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.company.entity.Employee;
import com.company.repository.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepo employeeRepo;

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepo.save(employee);
		
	}

	@Override
	public List<Employee> showAllEmployees() {
		return employeeRepo.findAll();
	}

	@Override
	public Employee showEmployeeById(Long id) {
		
		return employeeRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found :"+id));
		
		}

	@Override
	public Employee deleteEmployeeById(Long id) {
		
		Employee employee = employeeRepo.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"id not found"+id));
		employeeRepo.delete(employee);
		return employee;
		
	}

	@Override
	public Employee ModifyEmployeeById(Long Id, Employee employee) {
		Employee emp = showEmployeeById(Id);
		emp.setId(Id);
		return employeeRepo.save(emp);
	}

}
