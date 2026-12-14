package com.qsp.Dependency_Injection_Interface;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Demo_main {
	
     public static void main(String[] args) {
	 AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Train.class);
	 Train t = context.getBean(Train.class);
	 t.start();
	 context.close();
      }
}
