package com;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetOperations {

	
	public static void main(String[] args) {
		
		TreeSet<Integer> num=new TreeSet<Integer>(Arrays.asList(10,23,55,34));
		System.out.println(num);
		
		
		//set is as parent interface we can't create an object for interface
		//there is no order for hashSet
		Set<String> name=new HashSet<String>(Arrays.asList("AAA","ABC","BBBB", "AA","AAAAA"));
		System.out.println(name);
		
		//it maintain ascending order
		Set<String> name2=new TreeSet<String>(Arrays.asList("AAA","ABC","BBBB", "AA","AAAAA"));
		System.out.println(name2);
		
		//it won't consider duplicates
		Set<Integer> linkedHashSet=new LinkedHashSet<>(Arrays.asList(10,10,23,43,12,5,44));
		System.out.println(linkedHashSet);
	}
	
}
