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

import com.klu.model.Employee;
import com.klu.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
	@Autowired
	private  EmployeeService empService;
	
	@PostMapping("/saveEmp/{id}")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee e,@PathVariable Long id){
		Employee emp=empService.saveEmployee(e, id);
		return new ResponseEntity<>(emp,HttpStatus.CREATED);
	}
	@GetMapping("/getAllEmp")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		return ResponseEntity.ok(empService.getAllEmployee());
	}
	@GetMapping("/getEmpById/{id}")
	public ResponseEntity<Employee> getEmpById(@PathVariable Long id){
		return ResponseEntity.ok(empService.getEmpById(id));
	}
	@DeleteMapping("/deleteEmp")
	public ResponseEntity<String> DeleteEmployee(@PathVariable Long id){
		return ResponseEntity.ok(empService.deleteEmployee(id));
	}
}
