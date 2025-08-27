package com.workshop.basics;

import java.util.stream.Stream;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeeMain {
	
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.workshop");
//		Employee employee =(Employee) context.getBean("employee");
//		System.out.println(employee);
		
		String[] beanNames = context.getBeanDefinitionNames();
		Stream.of(beanNames).forEach(System.out::println);
		
		Employee employee1 = context.getBean("employee",Employee.class);
		System.out.println(employee1);
	}
	
}
