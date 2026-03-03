package com.klu.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.klu.beans.Course;
import com.klu.beans.Student;

public class CourseApp {
	public static void main(String[]args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		Student st = context.getBean("st",Student.class);
		Course c = context.getBean("c",Course.class);
		st.getStudentDetails();
		c.getCourseDetails();
		
	}

}
