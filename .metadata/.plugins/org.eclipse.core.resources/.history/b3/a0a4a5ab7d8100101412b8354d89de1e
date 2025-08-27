package com.workshop.constr;

import java.util.stream.Stream;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.workshop.basics.Employee;

public class StudentMain {
	
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.workshop");
		Student student = context.getBean("student",Student.class);
		System.out.println(student);
	}

}
