package com.programs;

import java.security.Identity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class StringFrequency {
	public static void main(String[] args) {
		

	//Finding the frequency of the fruits
	//These streams are working on collections hence we are working easily.
	List<String> fruits=new ArrayList<>(Arrays.asList("Apple","Mango","Apple","Banana","Guava"));
	 Map<String, Long> collect = fruits.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	      
	  System.out.println(collect);
	  
	  
	  //When we a string for frequency, how we can do?
	  //As streams don't work on String we need to convert the string to characters
	  String name="banana";
	  
	  //here .chars convert the string to integer values of the associated characters like A-65
	  //So the mapToObj will convert the integer to character
	  Map<Character, Long> collect2 = name.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())); 	 	
	  System.out.println(collect2);
	  
	  //If we need to stream the Array
	  int[] arr= {10,20,30,44,23};
	             Arrays.stream(arr).filter(n->(n%2==0)).forEach(n->System.out.println(n));
	       Long count=      Arrays.stream(arr).filter(n->(n%2==0)).count();
	       System.out.println(count);
	}
}
