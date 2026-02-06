package loops;

import java.util.Scanner;

public class Pra6 {
	
	//Write a program to calculate the factorial of a given number
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please eneter the number");
		int num=s.nextInt();
		int sum=1;
		for(int i=1;i<=num;i++) {
			sum*=i;
		}
		System.out.println("Factorial of the given number is :"+sum);
		s.close();
	}

}
