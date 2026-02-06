package array_programs;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
	
	public static void main(String[] args) {
		
	    String[] s=new String[4];
	    
	    for(int i=0;i<s.length;i++) {
	    	Scanner sc=new Scanner(System.in);
	    	System.out.println("Please provide the input");
	    	String input=sc.nextLine();
	    	s[i]=input;
	    	sc.close();
	    	
	    }
	    
//	    for(String st: s) {
//	    	
//	    }
	    System.out.println(Arrays.toString(s));
       
	}

}
