package com.qsp.valueInject;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qsp.config.Ioc_Configuration;

public class Demo_Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Ioc_Configuration.class);
		
//		Demo_Value d = context.getBean(Demo_Value.class);
//		Test_Value t = context.getBean(Test_Value.class);
//		Abc_Value a = context.getBean(Abc_Value.class);
//		
//		System.out.println(d);
//		System.out.println(t);
//		System.out.println(a);
		
		Data_Base_Config dbconfig = context.getBean(Data_Base_Config.class);
		System.out.println(dbconfig);
		
		context.close();
	}
}
