package com.klu.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.klu.beans.Course;
import com.klu.beans.Student;

public class StudentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//retreving spring container
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		//get the bean instance with values using spring context
		Student st=context.getBean("st",Student.class);
//		Course c = context.getBean("c",Course.class);
		st.getStudentDetails();
//		c.getCourseDetails();
	}

}
