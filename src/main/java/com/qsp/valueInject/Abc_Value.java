package com.qsp.valueInject;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Abc_Value {    //setter value injection
	int id ; 
	String name;
	String project;
	
	@Value("10")
	public void setId(int id) {
		this.id= id;
	}
	
	@Value("Grt")
	public void setName(String name) {
		this.name= name;
	}
	
	@Value("JAVA_SPRING")
	public void setProject(String project) {
		this.project = project;
	}

	@Override
	public String toString() {
		return "Abc_Value [id=" + id + ", name=" + name + ", project=" + project + "]";
	}
	
	
}
