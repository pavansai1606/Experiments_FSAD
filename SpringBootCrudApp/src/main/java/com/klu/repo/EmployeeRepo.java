package com.klu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.klu.model.Employee;
import java.util.List;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long>{
	//derived methods
	public List<Employee> findByName(String name);
	//custom methods
	@Query("select e from Employee e where e.salary=?1 ")
	public List<Employee> getAllEmpBysal(double salalry);
}
