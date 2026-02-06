package com.collections;

import java.util.Stack;import java.util.concurrent.atomic.AtomicBoolean;


//Stack was introduced in version 1.0
public class StackClass {
	public static void main(String[] args) {
		
		//Stack follows the LIFO principle
		//LIFO-Last in first out
		
		
		//In Vector and Array List we create an object with required initial capacity, but we can't able to do it in stack
		//Stack<String> stack1=new Stack<>(20);
//Creation
     	  Stack<String> stack=new Stack<>();
      	  Stack<String> stack1=new Stack<>();
      	  
     	  
     	  System.out.println(stack);
     	  
     	  System.out.println("_______________________________");
     	  
//Addition
     	  stack.add("Mohan");
     	  stack.add("Janu");
     	  stack.add("Iswarya");
     	  stack.add("Pavan");
     	  stack.add(0, "Kalki");
     	  stack1.add("King");
     	  stack1.add("Queen");
     	  stack1.add("Servent");
     	  
     	  System.out.println(stack);
     	 System.out.println("_______________________________");
     	  
//Retrieval
     	 System.out.println( stack.get(2));
     	System.out.println("_______________________________");
     	 
//Verification 
     	System.out.println(stack.contains("Mohan"));
     	System.out.println(stack.containsAll(stack1));
     	
     	System.out.println("_______________________________");
     	
//Update
     	System.out.println(stack1);
     	stack1.set(2,"Gowtham");
     	System.out.println(stack1);
     	System.out.println(stack.size());
     	System.out.println("_________________________________");
     	
//Deletion
     	System.out.println(stack);
     	stack.remove(2);
     	System.out.println(stack);
     	stack.clear();
     	System.out.println(stack);
     	System.out.println("____________________________________");
     	
     	
     	/*In stack in addition to vector we have 4 other methods
     	Push
     	POp
     	Peek
     	Search
     	 */
     	
     	Stack<String> colours=new Stack<>();
     	//Push
     	colours.push("Red");
     	colours.push("Black");
     	colours.push("White");
     	colours.push(null);
     	colours.push("White");
     	colours.push(null);
     	colours.push("White");
     	
     	
     	System.out.println(colours);
     	//Peek-it will print last element
     	System.out.println(colours.peek());
     	System.out.println(colours);
     	//POP-here it will remove the last element from stack
     	System.out.println(colours.pop());
    	System.out.println(colours);
    	//Search-Here it will search for given element from last, starts with "0"
    	System.out.println(colours.search("Red"));
    	//If we are trying to print the unknown element it prints -1
    	System.out.println(colours.search("Yellow"));
     	}

}
