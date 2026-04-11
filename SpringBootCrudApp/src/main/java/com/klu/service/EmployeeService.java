package com.klu.service;

import com.klu.model.Employee;
import java.util.List;

public interface EmployeeService {
	//store Employee details in the database
	Employee saveEmployee(Employee e);
	//Retrieving all the employee details
	List<Employee> getEmployees();
	//retriving the specific employee with id
	Employee getEmployee(Long id);
	//update the employee values with id
	Employee updateEmployee(Long id,Employee e);
	//delete the employee details from db
	String deleteEmployee(Long id);
	// get by name
	List<Employee> getEmpByName(String name);
	//get by salary
	List<Employee> getEmpBySalary(double salary);
}
