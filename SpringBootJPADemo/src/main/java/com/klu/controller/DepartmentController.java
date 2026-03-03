package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.service.EmployeeService;
import com.klu.model.Department;
import com.klu.service.DepartmentService;
@RestController
@RequestMapping("/dept")
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;
	
	@PostMapping("/savedept")
	public ResponseEntity<Department> saveDepartment(@RequestBody Department dept){
		Department deptm=deptService.saveDepartment(dept);
		return new ResponseEntity<>(deptm,HttpStatus.CREATED);
	}
	@GetMapping("/getAllDept")
	public ResponseEntity<List<Department>> getAllDepartment(){
		return ResponseEntity.ok(deptService.getAllDepartments());
	}
	@GetMapping("/getById/{id}")
	public ResponseEntity<Department> getDeptById(@PathVariable Long id){
		return ResponseEntity.ok(deptService.getDeptById(id));
	}
	@DeleteMapping("/deleteDept/{id}")
	public ResponseEntity<String> deleteDept(@PathVariable Long id){
		return ResponseEntity.ok(deptService.deleteDept(id));
	}
}
