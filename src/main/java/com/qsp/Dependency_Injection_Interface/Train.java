package com.qsp.Dependency_Injection_Interface;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Train {
	@Autowired
	private Engine engine;
	
	public void start() {
		engine.running();
	}
}
