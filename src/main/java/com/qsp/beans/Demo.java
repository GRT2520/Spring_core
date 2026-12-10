package com.qsp.beans;

import org.springframework.stereotype.Component;

@Component("d1")
public class Demo {
	{
		System.out.println("Demo object created");
	}
	public void m1() {
	   System.out.println("Demo bean class of m1()");
	}
}
