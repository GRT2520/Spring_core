package com.qsp.field_dependency;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qsp.config.Ioc_Configuration;

public class Demo_Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Ioc_Configuration.class);
		
		Employee em = context.getBean(Employee.class);
		System.out.println(em);
		
		Trainner tr = context.getBean(Trainner.class);
		System.out.println(tr);
		
		Student st = context.getBean(Student.class);
		System.out.println(st);
		
		context.close();
	}
}
