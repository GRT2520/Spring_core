package com.qsp.Dependency_Injection_Interface;

import org.springframework.stereotype.Component;

@Component("electric")
public class Electric_Engine implements Engine {
    
	@Override
	public void running() {
	   System.out.println("Electric engine is running");
		
	}
	
}
