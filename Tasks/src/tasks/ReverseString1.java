package tasks;

import java.util.Scanner;

public class ReverseString1 {
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please provide the word :");
		String word=s.nextLine();
		ReverseString1 r=new ReverseString1();
		r.reverseString(word);
		
		s.close();

	}
	void reverseString(String word) {
		int length=word.length();
		for(int i=length-1;i>=0;i--) {
			System.out.print(word.charAt(i));
		}
		 
	}

}
