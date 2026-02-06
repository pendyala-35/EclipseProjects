package loops;

import java.util.Scanner;

public class Pra4 {
	//Write a program that prints the multiplication table of a given number (e.g., for 5, print 5x1=5, 5x2=10,... 5x10=50).
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter the number :");
		int num=sc.nextInt();
		
		for(int i=1;i<=10;i++) {
			System.out.println(i+"x"+num+"="+(i*num));
		}
		sc.close();
	}

}
