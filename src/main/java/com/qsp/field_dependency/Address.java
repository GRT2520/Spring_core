package com.qsp.field_dependency;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("752101")
	private String pin;
	
	@Value("BBSR")
	private String city;
	
	@Value("Hanspal")
	private String location;

	@Override
	public String toString() {
		return "Address [pin=" + pin + ", city=" + city + ", location=" + location + "]";
	}
	
	
}
