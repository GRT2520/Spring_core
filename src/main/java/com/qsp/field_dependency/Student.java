package com.qsp.field_dependency;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Student {
	@Value("1")
	private int id;
	
	@Value("udit")
	private String name;
	
	@Value("82")
	private int marks;
	
	private Address add;
	
	
	//constructor dependency injection or @RequiredArgConstructor in LOMBOK
	public Student(Address add) {
		this.add = add;
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", add=" + add + "]";
	}


	
	
}
