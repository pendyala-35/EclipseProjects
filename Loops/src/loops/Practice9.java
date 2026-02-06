package loops;

import java.util.Scanner;

public class Practice9 {

	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the String");
		  
		String name=s.nextLine();
		int length=name.length();
		
		for(int i=0;i<length;i++) {
			System.out.println(name.charAt(i));
		}
		s.close();
		
	}
}
