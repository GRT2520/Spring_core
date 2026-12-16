package com.qsp.Dependency_Injection_Interface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;

@Component
public class Train {
	@Autowired
	@Qualifier("electric")
	private Engine diesel;
	
	public void start() {
		diesel.running();
	}
	
//	@PostConstruct    //init()
//	public void checkObject() {
//		if(engine != null) System.out.println("Train object is created");
//	}
//	
//	@PreDestroy   //destroy()
//	public void relese() {
//		System.out.println("All dependencies relesed");
//	}
}
