package com.qsp.valueInject;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Data_Base_Config {
	@Value("${db.url}")   //expression language
	private String url;
	
	@Value("${db.user}") 
	private String user;
	
	@Value("${db.password}") 
	private String password;

	@Override
	public String toString() {
		return "Data_Base_Config [url=" + url + ", user=" + user + ", password=" + password + "]";
	}
	
	
}
