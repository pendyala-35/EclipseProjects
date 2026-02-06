package com;

import java.util.HashMap;
import java.util.Map;

public class MapInjava_94 {
	
	public static void main(String[] args) {
		
		Map students=new HashMap<>();
		students.put("Mohan", 77);
		students.put("Mukul", 56);
		students.put("sai", 64);
		students.put("Venkat", 66);
		students.put("Gagan", 88);
		students.put("Teja", 55);
		//here it is taking all kinds of data as key and value because here we are not specified the key and value
		students.put(88,  "noaha");
		
		System.out.println(students);
		
		System.out.println("-------------------------");
		
		Map<String, Integer> students1=new HashMap<>();
		students1.put("Mohan", 77);
		students1.put("Mukul", 66);
		students1.put("sai", 64);
		students1.put("Venkat", 66);
		//as we observe the below two values key should be unique but value can be same
		//here key follows set rules and value follows list rules
		students1.put("Mukul", 88);
		students1.put("Gagan", 88);
		students1.put("Teja", 55);
		//here it is not taking all kinds of data as key and value because here we are specified the key and value
		//students1.put(88,  "noaha");
		
		System.out.println(students1);
		
		
		//By using keyset() we will get the all the keys present
		System.out.println(students1.keySet());
		
		//Here by is using values(), we will get all the values
		System.out.println(students1.values());
		
		
		//here keyset will get the key and by using this we will get the value
		for( String key: students1.keySet()) {
			System.out.println(key+" : "+students1.get(key));
		}
		
	}

}
