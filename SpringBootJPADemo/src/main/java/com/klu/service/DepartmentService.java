package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.klu.model.Department;
import com.klu.repo.DepartmentRepo;

@Service
public class DepartmentService {
	@Autowired
	private DepartmentRepo departmentRepo;
	
	//save department
	public Department saveDepartment(Department dept) {
		return departmentRepo.save(dept);
	}
	//get all department
	public List<Department> getAllDepartments(){
		return departmentRepo.findAll();
	}
	//get dept based on id
	public Department getDeptById(Long id) {
		return departmentRepo.findById(id).orElseThrow();
	}
	public String deleteDept(Long id) {
		Department exist=departmentRepo.findById(id).orElse(null);
		if(exist==null) {
			return "department not found";
		}
		departmentRepo.deleteById(id);
		return "Sucessfully deleted";
		
	}
	
}
