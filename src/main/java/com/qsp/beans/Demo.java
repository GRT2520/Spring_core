package com.qsp.beans;

//import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("d1")
//@Lazy
public class Demo {
	{
		System.out.println("Demo object created");
	}
	public void m1() {
	   System.out.println("Demo bean class of m1()");
	}
}
