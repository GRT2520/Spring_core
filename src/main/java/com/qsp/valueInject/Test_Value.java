package com.qsp.valueInject;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Test_Value { //constructor field injection
	int id ;
	String name;
	String address;
	String location;
	
	public Test_Value(@Value("2") int id, @Value("Gyana") String name, @Value("Naharkanta") String address, @Value("Bhubaneswar")String location) { //constructor value Injection
		this.id = id;
		this.name = name;
		this.address = address;
		this.location = location;
	}
	@Override
	public String toString() {
		return "Test_Value [id=" + id + ", name=" + name + ", address=" + address + ", location=" + location + "]";
	}
	
	
}
