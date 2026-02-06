package tasks;

import java.util.Scanner;

public class EvenAnd5Multiple {
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number");
		int num=s.nextInt();
		
		if(num%2==0 && num%5==0) {
			System.out.println("Given number is Even and 5 mutliple");
		}
		else if(num%2==0) {
			System.out.println("Given number is even but not 5 multiple");
		}
		else if(num%2!=0&&num%5==0) {
			System.out.println("Given number is odd but 5 multiple");
		}
		else {
			System.out.println("Given number is odd");
		}
		s.close();
	}

}
