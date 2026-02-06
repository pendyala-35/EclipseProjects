package loops;

import java.util.Scanner;

public class FindTheLargestDigitOfTheGivenNumbers {
	
	//Find the Largest Digit in a Number 
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the number");
		 int num=s.nextInt();
		 
		 int temp=num;
		 int largestNumber=0;
		 int currentNumber=0;
		 
		 while(temp>0) {
			 currentNumber=temp%10;
			 if(currentNumber>largestNumber) {
				 largestNumber=currentNumber;
			 }
			temp= temp/10;
			 
			 
		 }
		 System.out.println("Largest of given number is :"+largestNumber);
		 
	}

}
