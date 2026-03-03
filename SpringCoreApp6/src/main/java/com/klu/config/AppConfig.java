package com.klu.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.klu.beans.Address;
import com.klu.beans.Student;

@Configuration
public class AppConfig {
	//configure address class object as bean
	@Bean
	public Address getAddress() {
		Address a=new Address();
		a.setState("AP");
		a.setStreet("One Town");
		a.setCity("Vijaywada");
		return a;
	}
	//Configure Student class as bean
	@Bean
	public Student getStudent() {
		Student s=new Student();
		s.setEmail("hari@gmail.com");
		s.setSid(1001);
		s.setSname("Hari");
		return s;
	}
	
}
