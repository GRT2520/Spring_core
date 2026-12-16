package com.qsp.Dependency_Injection_Interface;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("steam")
@Primary
public class Steam_Engine implements Engine{

	@Override
	public void running() {
		System.out.println("Steam engine is running");
		
	}

}
