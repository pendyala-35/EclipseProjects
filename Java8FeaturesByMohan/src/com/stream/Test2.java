package com.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test2 {
	
	public static void main(String[] args) {
		
		
		List<Integer> nums=new ArrayList<>(Arrays.asList(10,20,30,40,50));
		
		    //sum
		    Integer sum = nums.stream().reduce(0,(a,b)->a+b);
		    System.out.println(sum);
		    
		    
		    //Product or multiplication
		    Integer product = nums.stream().reduce(1,(a,b)->a*b);
	        System.out.println(product);
	        
	        //Concating the string
	        List<String> names=new ArrayList<>(Arrays.asList("Pendyala","Mohana","Venkata","Sai"));
	        
	        String concate = names.stream().reduce("",(a,b)->a+" "+b).trim();
	        System.out.println(concate);
	
	
	}

}
