package com.qsp.config;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.qsp")
@PropertySource("classpath:appinfo.properties")
public class Ioc_Configuration {

	@Bean("randaom")
//	@Lazy
	public Random createRandom() {
		System.out.println("Random object created");
		return new Random();
	}
}
