package com.qsp.field_dependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	@Value("1")
	private int empID;
	
	@Value("Hitesh")
	private String name;

	
	
	@Autowired
	private Address address; //field dependency injection
	// Dependency is Address object
	// Target is Employee
	
	@Override
	public String toString() {
		return "Employee [empID=" + empID + ", name=" + name + "]";
	}
}
