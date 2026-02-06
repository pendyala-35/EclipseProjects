package com;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayListInJava_92 {
	
	public static void main(String[] args) {
		//Here I am not mentioned the generic hence it will take all types of values
		//As I am using collection here I can't be able to create a object for Collection because it is an interface
		//If we are using collection we can't be able to use index directly.
		Collection num=new ArrayList();
		 num.add(3);
		 num.add(4);
		 num.add(6);
		 num.add(4);
		 num.add(7);
		 
		 System.out.println(num);
		 
		 
		 //Here as I am using collection each and every character is taken as object so we can't able to put in integer
		 //So I am explicitly type casting to integer
		 for(Object nums: num) {
			 nums=(Integer)nums;
			 System.out.println(nums);
			 
		 }
		 System.out.println("______________________________");
		 //Here as I am using generic's we can be able to provide only integer values
		 Collection<Integer> num1=new ArrayList<>();
		 num1.add(2);
		 num1.add(5);
		 num1.add(8);
		 num1.add(3);
		 num1.add(9);
		// num1.add("7");-> As it is a String it shows a compile time  exception
		 System.out.println(num1);
		 
		 //here no need to type cast because it is written with generic's
		 for(int nums1:num1) {
			 System.out.println(nums1);
		 }
		 
		 //here I am not able to get the index values because here I am using collection interface
		// System.out.println(num1.get(2));
		 
		
		 
		 System.out.println("__________________________________");
		 
		 
		 //Here I am using List, hence we can be able to access index here
		 List<Integer> num3=new ArrayList<Integer>();
		 num3.add(2);
		 num3.add(5);
		 num3.add(8);
		 num3.add(3);
		 num3.add(9);
		 
		 System.out.println(num3);
		 
		 //As I am using list here I can be able to access index here
		 //here by using get method we will get the number assigned at the index by giving index number
		 System.out.println(num3.get(2));
		 //Here By using the character we will get the index
		 System.out.println(num3.indexOf(3));
		 
		 System.out.println("--->");
		 for(int nums3: num3) {
			 System.out.println(nums3);
		 }
	}

}
