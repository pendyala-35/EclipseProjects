package com;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:mohan.properties")
@ComponentScan(basePackages = "com")
public class Config {
	
	

}
