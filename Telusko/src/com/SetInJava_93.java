package com;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetInJava_93 {
	
	public static void main(String[] args) {
		
		//Here we are writing set collection in java
		//It won't follow the order
		//It will take duplicate but won't print the duplicate
		
		Set<Integer> set=new HashSet<>();
		set.add(83);
		set.add(55);
		set.add(45);
		set.add(55);
		set.add(62);
		
		
		//here we can't be able to use get methods because it won't have indexing and no duplicate values
		System.out.println(set);
		
		for(int n: set) {
			System.out.println(n);
		}
	System.out.println("________________________________");
	
	
	//here Tree set follow the ascending order
	//no duplicates
	Set<String> name=new TreeSet<String>();
	name.add("Mohan");
	name.add("Apple");
	name.add("Kalki");
	name.add("Raj");	
	name.add("Raaj");
	name.add("Hari");
	name.add("Raj");
	
	System.out.println(name);
	
	for(String n1: name) {
		System.out.println(n1);
	}
	
	System.out.println("-->");
	
	//here for getting the all values we can use a default method Iterator.
	//hasNext() method will check is there any next value or not
	//next() method will move to next value
	
	Iterator<String> names=name.iterator();
	while(names.hasNext()) {
		System.out.println(names.next());
	}
	
	}

}
