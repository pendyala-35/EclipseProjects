package com.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LLClass {
	public static void main(String[] args) {
		//Here linked list is implementing List and Deque
		//We can write in all these possible ways
		
//Creation
		Collection<Integer> list=new LinkedList<>();
		Iterable<Integer> list1=new LinkedList<>();
		Queue<Integer> list2=new LinkedList<>();
		List<String> list3=new LinkedList<>();
		LinkedList<String> list4=new LinkedList<>();
		//we can add different list objects as well 
		ArrayList<String> arraylist=new ArrayList<>();
		arraylist.add("s1");
		arraylist.add("s2");
		arraylist.add("s3");
		
//Addition
		list4.add("A1");
		list4.add("A2");
		list4.add(null);
		list4.add("A2");
		list4.add(null);
		list4.add("A2");
		list4.add("A3");
		list4.add("A4");
		list4.add(2,"AA");
		
		for (String string : list4) {
			System.out.println(string);
		}
		
		
		list3.add("A1");
		list3.add("A2");
		list3.add(null);
		
		System.out.println(list4);
		list4.addAll(list3);
		System.out.println(list4);
		//list4.addAll(arraylist);
		list4.addAll(0,arraylist);
		System.out.println(list4);
		System.out.println("------------------------------------");
		
//Deletion
		list4.remove(2);
		System.out.println(list4);
		list4.remove("AA");
		System.out.println(list4);
		//if you won't specify anything it will remove first object or we can use removeFirst
		//list4.remove();
		list4.removeFirst();
		System.out.println(list4);
		//If you give last it will remove last
		list4.removeLast();
		System.out.println(list4);
		//list4.removeAll(list3);
		//System.out.println(list4);
		System.out.println(list3);
		list3.clear();
        System.out.println(list3);
        System.out.println("------------------------------------");
        
//retrieval
       System.out.println( list4.get(2));
       
//Verification
        System.out.println(list4.contains(null));
        
//Update
        list4.set(0, "Mohan");
        System.out.println(list4.get(0));
        
        //Linkedl list is not synchronized so we need do it manually
        Collections.synchronizedList(list4);	
        
}

}
