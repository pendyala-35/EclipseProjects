package loops;

import java.util.Scanner;

public class Pra5 {
	//Write a program to calculate the sum of numbers from 1 to n, where n is given as input.
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please eneter the number");
		int num=s.nextInt();
		int total=0;
		for(int i=1;i<=num;i++) {
			total+=i;
		}
		System.out.println("Total of given number is : "+total);
		s.close();
	}

}
