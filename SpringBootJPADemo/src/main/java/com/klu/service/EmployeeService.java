package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Department;
import com.klu.model.Employee;
import com.klu.repo.DepartmentRepo;
import com.klu.repo.EmployeeRepo;
import java.util.List;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepo employeeRepo;
	@Autowired
	private DepartmentRepo departmentRepo;
	
	//save Employee
	public Employee saveEmployee(Employee e,Long dept_id) {
		Department dept=departmentRepo.findById(dept_id).orElseThrow();
		e.setDept(dept);
		return employeeRepo.save(e);
	}
	//get all employees 
	public List<Employee> getAllEmployee(){
		return employeeRepo.findAll();
	}
	//get by id
	public Employee getEmpById(Long id) {
		return employeeRepo.findById(id).orElse(null);
	}
//	//update Employee
//	public Employee updateById(Long id,Employee e) {
//		Employee exist=employeeRepo.findById(id).orElse(null);
//		if(exist==null) {
//			return null;
//		}
//		exist.setDept(e.getDept());
//		exist.setDesig(e.getDesig());
//		exist.setName(e.getName());
//		exist.setSal(e.getSal());
//		return exist;
//	}
	//delete by id
	public String deleteEmployee(Long id) {
		Employee exist=employeeRepo.findById(id).orElse(null);
		if(exist==null) {
			return "employee not found";
		}
		employeeRepo.deleteById(id);
		return "employee Sucessfully deleted";
	}
	
	
}
