package tasks;

import java.util.Scanner;

public class SumOfEvenAndOddNumbers {
	
	
	//Sum of Even and Odd Numbers 
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the number");
		 int num=s.nextInt();
		 int even=0;
		 int odd=0;
		 
		 while(num>0) {
			 if(num%2==0) {
				 even+=num;
			 }else {
				 odd=odd+num;
			 }
			 num--;
		 }
		 System.out.println("Sum of Even numbers :"+even);
		 
		 System.out.println("Sum of odd numbers :"+odd);
		 
		 
		 
		 s.close();
		
	}

}
