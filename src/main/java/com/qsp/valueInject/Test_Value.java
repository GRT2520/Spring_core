package com.qsp.valueInject;

public class Test_Value {
	int id ;
	String name;
	String address;
	String location;
	public Test_Value(int id, String name, String address, String location) {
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
