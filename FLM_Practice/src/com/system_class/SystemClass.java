package com.system_class;

import java.io.Console;
import java.util.Properties;
import java.util.Scanner;

public class SystemClass {
	
	//for getting the OS name
	public static void main(String[] args) {
		
		System.out.println(System.getProperty("os.name"));
		
		//for system properties
		Properties p=System.getProperties();
		System.out.println(p);
		System.out.println(System.getProperties());
		
		long start=System.nanoTime();
		int a=10,b=20;int c=30;
		System.out.println(a+b);
		long end=System.nanoTime();
		
		//for accessing nanoTime
		System.out.println(end-start);
		System.out.println(System.nanoTime());
		
		
		//for accessing console
		Console co=System.console();
		System.out.println(co);
		
		
		//to exit from the code
		//System.exit(0);
		
		
		//for getting environment details
		System.out.println(System.getenv());
		
		//setting and getting system properties
		System.setProperty("Mohan", "Sai");
		System.out.println(System.getProperty("Mohan"));
		
		//HashCode check
		System.out.println("HashCode :"+ System.identityHashCode("Hello"));
		System.out.println("HashCode :"+ System.identityHashCode("Hello"));
		
		System.out.println(System.getProperty("user.dir"));
		
		System.gc();
		
		
		
	}

}
