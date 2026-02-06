package loops;

import java.util.Scanner;

public class Pra7 {
//Write a program to print a right-angled triangle pattern using asterisks (*)
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Please eneter the number");
		int num=s.nextInt();
		
		
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println("");
			
		}
		s.close();
	}
}
