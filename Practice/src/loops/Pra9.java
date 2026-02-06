package loops;

import java.util.Scanner;

public class Pra9 {
	//Write a program that uses a do-while loop to take user input until the user enters a specific number (e.g., -1).
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		int  num;
		do {
			System.out.println("If you enter -1 it ill end the loop.");
			num=s.nextInt();
		}while(num!=-1);
	}
	

}
