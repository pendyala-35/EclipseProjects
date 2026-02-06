package com.primary;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Airtel implements Sim {

	public void calling() {
		System.out.println("Calling from airtel");
		
	}

}
