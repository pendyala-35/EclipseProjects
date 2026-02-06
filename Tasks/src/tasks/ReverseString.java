package tasks;

import java.util.Scanner;

public class ReverseString {
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the input");
		String word=s.nextLine();
		
		
		
		int length=word.length();
		for(int i=length-1;i>=0;i--) {
			System.out.print(word.charAt(i));
		}
		
		s.close();
	}

}
