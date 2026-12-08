package com.qsp.mains;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qsp.config.Ioc_Configuration;

public class Demo_IOC1 {
   public static void main(String[] args) {
	AnnotationConfigApplicationContext con = new AnnotationConfigApplicationContext(Ioc_Configuration.class);
	con.close();
}
}
