package com.stream;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class HashMapFunctions {
	
	public static void main(String[] args) {
		
		Map<Integer, String> names=new HashMap<>();
		names.put(1, "Fayaz");
		names.put(2, "Mohan");
		names.put(3, "Nani");
		
		names.entrySet().stream().forEach((n)-> System.out.println(n.getKey()+" - "+ n.getValue()));
	
		
		names.keySet().stream().forEach(k->System.out.println(k));
	
	    names.values().stream().forEach(v-> System.out.println(v));
	    
	    Map<Integer, String> filtered=names
	    		    .entrySet()
	    		    .stream()
	    		    .filter(e-> e.getKey()>=2)
	    		    .collect(Collectors.toMap(e1-> e1.getKey(), e2->e2.getValue()));
	    
	    System.out.println(filtered);
	    
	    Map<String, String> course=new HashMap<>();
	    course.put("String1", "Course1");
	    course.put("String2", "Course2");
	    course.put("String3", "Course1");
	    course.put("String4", "Course1");
	    
	    course.entrySet().stream().filter(c-> c.getValue().equals("Course1")).map(c-> c.getKey()).forEach(e->System.out.println(e));
	    		
	
	}

}
