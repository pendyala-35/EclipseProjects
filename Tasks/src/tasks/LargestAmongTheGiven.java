package tasks;

import java.util.Scanner;

public class LargestAmongTheGiven {
	
	//We are writing this code to find the largest number in the given number
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number");
		int num=s.nextInt();
		LargestAmongTheGiven l=new LargestAmongTheGiven();
		int result=l.largeNumber(num);
		System.out.println("Largest number among the given number is :"+result);
	}
		
		int largeNumber(int num) {
			int largestNumber=0;
			while(num>0) {
				int num1=num%10;
				if(num1>largestNumber) {
					largestNumber=num1;
				}
				num=num/10;
			}
//			System.out.println("Largest number among the given number is :"+largestNumber);
			return largestNumber;
			
		}
	

}
