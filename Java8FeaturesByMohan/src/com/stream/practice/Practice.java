package com.stream.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Practice {
	
	public static void main(String[] args) {
		
		
		List<Integer> values=Arrays.asList(1,2,3,4,5,6,7,8);
		List<String>  words=Arrays.asList("Pendyala","Mohana","venkata","sai");
		
		//for adding all the given integers
		Integer sum=values.stream().reduce(0, (a,b)->(a+b));
		System.out.println(sum);
		
		
		//for performing products of all the given integers
		Integer product=values.stream().reduce(1, (a,b)->a*b);
		System.out.println(product);
		
		String concat=words.stream().reduce("",(a,b)->(a+" "+b));
		System.out.println(concat.trim());
		
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

		List<String> result = names.stream()
		    .filter(name -> name.length() > 3)            // Intermediate
		    .map(String::toUpperCase)                     // Intermediate
		    .sorted()                                     // Intermediate
		    .collect(Collectors.toList());
		
		System.out.println(result);
	}

}
