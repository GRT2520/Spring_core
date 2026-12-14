package com.qsp.Dependency_Injection_Interface;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qsp.config.Ioc_Configuration;

public class Demo_main {
	
     public static void main(String[] args) {
	 AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Ioc_Configuration.class);
	 Train t = context.getBean(Train.class);
	 t.start();
	 context.close();
      }
}
