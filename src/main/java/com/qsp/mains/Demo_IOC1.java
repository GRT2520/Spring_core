package com.qsp.mains;

import java.util.Random;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qsp.Dependency_Injection_Interface.Train;
import com.qsp.beans.Demo;
import com.qsp.config.Ioc_Configuration;

public class Demo_IOC1 {
   public static void main(String[] args) {
	AnnotationConfigApplicationContext con = new AnnotationConfigApplicationContext(Ioc_Configuration.class);
	Demo d1 = (Demo) con.getBean("d1");  // Downcasting from Object to Demo
	Random r1 = con.getBean(Random.class); // If u do not want to use downcasting then use by Classname.class
	d1.m1();
	Train t = con.getBean(Train.class);
	t.start();
	con.close();
}
}
