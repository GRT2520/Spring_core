package com.qsp.Dependency_Injection_Interface;

import org.springframework.stereotype.Component;

@Component("diesel")
public class Diesel_Engine implements Engine {

	@Override
	public void running() {
		System.out.println("Diesel engine is running");
		
	}

}
