package com.qsp.valueInject;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo_Value {

	@Value("1")
	private int roll ;  // field or variables value injection
	
	@Value("GRT")
	private String name;
	
	@Value("155000.78")
	private double salary;

	@Override
	public String toString() {
		return "Demo_Value [roll=" + roll + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	
}
