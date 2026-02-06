package tasks;

import java.util.Scanner;

public class LargestNumber {
	
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter three numbers");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		
		if(num1>num2 && num1>num3) {
			System.out.println("The largest number in the given input is :"+num1);
		}
		else if(num2>num3) {
			System.out.println("The largest number in the given input is :"+num2);
		}
		else {
			System.out.println("The largest number in the given input is :"+num3);
		}
		sc.close();
	}

}
