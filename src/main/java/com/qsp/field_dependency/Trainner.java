package com.qsp.field_dependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Trainner {
	@Value("YOGI BABA")
	private String name;
	
	@Value("10")
	private String experince;
	
	private Address address;
	
	@Autowired  // setter dependency injection
	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Trainner [name=" + name + ", experince=" + experince + ", address=" + address + "]";
	}
	
	
	
}
