package com.collections;

import java.util.Arrays;
import java.util.Vector;


//Vector is introduced in java 1.0 version
//Collections are introduced in java 1.2 version
//Generic's are introduced in java 1.5 version
//Genric's are created for wrapper classes only.
public class VClass {
	  public static void main(String[] args) {
		
		  
//Creation	
		 Vector v1=new Vector<>();
		 
//Addition using add		 
		  v1.add("Mohan");
		  v1.add("Hari");
		  v1.add("Tapana");
		  //By giving 0 at first place it is giving the index priority as 0-index
		  v1.add(0,"Harsha");
		  v1.add("kiran");
		  v1.add("uday");
		  
		  
		  
	
		  //for getting the size
		//size- number of elements present in the list
		  System.out.println(v1.size());
		  //Capacity- the capacity of an array that can accommodate 
		  System.out.println(v1.capacity());
		  
		  System.out.println(v1);
		  
		  Vector v2=new Vector<>();
		  v2.add("Suresh");
		  v2.add("Ramesh");
		  	  
		  
		  //here addAll is used to add all the elements in vector 2 object V2
		  v1.addAll(v2);
		  
		  System.out.println(v1);
		  
		  //By using addAll method if we want add another method using an index value
		  v1.addAll(0,v2);
		  System.out.println(v1);
		  
//Retrieval		  
		  //here we are using get method to retrieval of elements
		 System.out.println( v1.get(3));
		 
//Deletion		 
		 //remove by index
		 v1.remove(2);
		 System.out.println(v1);
		 
		 //remove by element name
		 v1.remove("Mohan");
		 System.out.println(v1);
		 
		 //remove all by using an object
		 v1.removeAll(v2);
		 System.out.println(v1);
		 
		 //For removing all the list
	     //v1.clear();      
		 //System.out.println(v1);
//verification	
		 
		 Vector v3=new Vector<>();
		 v3.add("Hari");
		 v3.add("Tapana");
		 System.out.println(v1.contains("Hari"));
		 System.out.println(v1.contains("Mohan"));
		 
		 //IT will check the complete collection
		 System.out.println(v1.containsAll(v2));
		 System.out.println(v1.containsAll(v3));
		
		 
//Update
		 System.out.println(v1);
		 v1.set(1, "Mohan");
		 System.out.println(v1);
		 System.out.println(v1.firstElement());
		 System.out.println(v1.lastElement());
		 System.out.println(v1.isEmpty());
		 
		 //We can put all the elements in an object
		 Object[] arr=v1.toArray();
		 System.out.println(Arrays.toString(arr));
		 
		 //we can initially put the capacity initially as well
		 Vector v4=new Vector<>(30);
		 v4.add("Hari");
		 v4.add("Tapana");
		 System.out.println(v4.size());
		 System.out.println(v4.capacity());
		 
		 //when we are giving the elements from object the capacity is equal to size of an array
		 Object[] array=new Object[]{1,2,4,5,6};
		 Vector v5=new Vector<>(Arrays.asList(array));
		 System.out.println(v5);
		 System.out.println(v5.size());
		 System.out.println(v5.capacity());
		  
	}

}
