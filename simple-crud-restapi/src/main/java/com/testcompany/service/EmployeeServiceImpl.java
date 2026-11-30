package com.testcompany.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.testcompany.entity.Employee;
import com.testcompany.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	private final EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	
	@Override
	public Employee saveEmployeeDetails(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> showAllEmployee() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee pickEmployeeById(long id) {
		return employeeRepository.findById(id).orElseThrow(()-> new ResponseStatusException(
				HttpStatus.NOT_FOUND, " employee not found"+id));
		
	}


	@Override
	public List<Employee> pickEmployeeByName(String name) {
		return employeeRepository.findByNameAllIgnoringCase(name);
	}


	@Override
	public Employee deleteEmployeeById(Long id) {
		/// delete method
		Employee employee = pickEmployeeById(id);
		employeeRepository.delete(employee);
		return employee;
	}





	

}
