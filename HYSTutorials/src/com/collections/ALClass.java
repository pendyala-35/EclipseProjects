package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ALClass {
	public static void main(String[] args) {
		//At the time of ONject creation, the capacity of an ArrayList is "0"

		
//Creation
		ArrayList<Integer> arraylist=new ArrayList<>();
		ArrayList<Integer> arraylist2=new ArrayList<>();
		//We can specify the array list size initially (Ex:200)
		ArrayList<Integer> arraylist3=new ArrayList<>(200);
		
		
		//here we are adding the integer array to the arrayList using an asList
		Integer[] integer=new Integer[] {1,2,3,4,5};
		ArrayList<Integer> arrayList4=new ArrayList<>(Arrays.asList(integer));
		
//Addition
		//When you add the first element the capacity is 10 initially, it will increase 1.5x times
		arraylist.add(10);
		arraylist.add(30);
		arraylist.add(0,54);
		System.out.println(arraylist);
		System.out.println(arraylist.size());
		//Here we can't be able to use capacity
		//System.out.println(arraylist.Capacity());
		
		arraylist2.add(33);
		arraylist2.add(23);
		arraylist2.add(78);
		arraylist.addAll(arraylist2);
	    //arraylist.addAll(0, arraylist2);
		
		System.out.println(arraylist);
		System.out.println(arraylist2);
		arraylist2.addAll(arrayList4);
		System.out.println(arraylist2);
		System.out.println("--------------------------------");
		
//Retrieval
		System.out.println(arraylist.get(3));
		System.out.println(arraylist2.get(4));
		
		System.out.println("--------------------------------");
		
//Deletion
		System.out.println(arraylist.remove(3));
		System.out.println(arraylist2.removeAll(arrayList4));
		arraylist2.clear();
		System.out.println(arraylist2);
		
//Verification
		
		System.out.println(arraylist.contains(1));
		arraylist2.add(1);
		System.out.println(arraylist2.contains(1));
		System.out.println(arraylist.containsAll(arraylist2));
		arraylist.addAll(arraylist2);
		System.out.println(arraylist.containsAll(arraylist2));
		
		
//Updation
		arraylist.set(0, 12);
		System.out.println(arraylist.get(0));
		
//All methods
		System.out.println(arraylist.size());
		System.out.println(arraylist.isEmpty());
		
		int sum=0;
		for(Integer total:arraylist) {
			  sum+= total;
		}
		int sum1=0;
		for(int i=0;i<arraylist.size();i++) {
			sum1+=arraylist.get(i);
		}
		System.out.println(arraylist);
		System.out.println(sum);
		System.out.println(sum1);
		
		//By default arrayList in non synchronized, so we need to declare it explicitly.
		Collections.synchronizedCollection(arraylist);
	}

}
