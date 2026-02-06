package com.stream.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Practice2 {
	
	public static void main(String[] args) {
		
//		//Given a sentence we need to find the word which have highest length
//		String s="I am learning java very fast";
//		
//	    String ans= Arrays.stream(s.split(" ")).max(Comparator.comparing(String::length)).get();
//		System.out.println(ans);
//		
//		String s1="Pendyala Mohana Venkata Sai";
//		String result= Arrays.stream(s1.split(" ")).max(Comparator.comparing(String::length)).get();
//		System.out.println(result);
//		
//		String large=Arrays.stream(s1.split(" ")).max(Comparator.comparing(String::length)).get();
//		System.out.println(large);
//		
//		String result1=Arrays.stream(s1.split(" ")).min(Comparator.comparing(n->n.length())).get();
//		System.out.println(result1);
//		
//		
//		//Remove duplicates from the given String and return in the same order
//		String s2="aabgaccads";
//        Arrays.stream(s2.split("")).distinct().forEach(n->System.out.print(n));
//        System.out.println();
//        Arrays.stream(s2.split("")).distinct().forEach(System.out::print);
//        System.out.println();
//        
//       //Please find the 2nd or nth largest word in the given sentense
//        String s3="Java is one of the best coding language";
//        String second=Arrays.stream(s3.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(0).findFirst().get();
//        System.out.println(second);
//        
//        String second1= Arrays.stream(s3.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
//        System.out.println(second1);
//        
//        //Find the length of the second largest word in the given sentense
//        String s4="Very well bowling by Bumrah";
//        int secondLength= Arrays.stream(s4.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get().length();
//        System.out.println(secondLength);
//        
//        //Given a word, need to find the occurrence of each word
//        String s5="I am learning steams in java java";
//      // Map<String, Long> sortedwithLength= Arrays.stream(s5.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//        Map<String, Long> sortedwithLength= Arrays.stream(s5.split(" ")).collect(Collectors.groupingBy(x->x,Collectors.counting()));
//        System.out.println(sortedwithLength);
        
        
       // Given a sentense, need to find the words with given number of vowels:
        	String s6= "I am learning stream API in java";
          	Arrays.stream(s6.split(" ")).filter(x-> x.replaceAll("[^aeiouAEIOU]", "").length()==2).forEach(System.out::println);
          	Arrays.stream(s6.split(" ")).filter(x-> x.replaceAll("[^aeiouAEIOU]", "").length()==3).forEach(System.out::println);
          	Arrays.stream(s6.split(" ")).filter(x-> x.replaceAll("[^aeiouAEIOU]", "").length()==1).forEach(n->System.out.println(n));
        
       //Given a list of integers, we need to divide this list into two list one having even numbers and another having odd numbers.
       List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9);
      List<List<Integer>> sortedList=list.stream().collect(Collectors.groupingBy(s->s%2==0, Collectors.toList())).entrySet().stream().map(x->x.getValue()).toList();
       System.out.println(sortedList);
	}

}
