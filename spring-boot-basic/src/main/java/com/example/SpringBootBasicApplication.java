package com.example;

import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.workshop.basics.Employee;
import com.workshop.constr.Student;

@SpringBootApplication(scanBasePackages = {"com.workshop","com.example"})
public class SpringBootBasicApplication implements CommandLineRunner  {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBasicApplication.class, args);
	}
	
//	@Autowired
//	private ApplicationContext context;
	
	@Autowired
	private Employee employee;
	
	@Autowired
	private Student student;

	@Override
	public void run(String... args) throws Exception {
		
//		String[] beanNames = context.getBeanDefinitionNames();
//		Stream.of(beanNames).forEach(System.out::println);
		
		System.out.println(employee);
		System.out.println(student);
	}

}
