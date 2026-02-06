package tasks;

import java.util.Scanner;

public class SumOfMultipleOf3And5 {
	
	//Find the Sum of Multiples of 3 and 5 up to N 
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the number");
		 int num=s.nextInt();
		 
		 int multipleOf3=0;
		 int multipleOf5=0;
		 
		 while(num>0) {
			 if(num%3==0) {
				 multipleOf3+=num;
			 }
			 if(num%5==0) {
				 multipleOf5+=num;
			 }
			 num--;
			 
		 }
		System.out.println("Addition of 3 and 5 multiples is :"+(multipleOf5+multipleOf3));
		 
		 s.close();
	}

}
