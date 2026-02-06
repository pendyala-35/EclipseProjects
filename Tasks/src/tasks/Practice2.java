package tasks;

import java.util.Scanner;

public class Practice2 {
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please provide the input");
		String word=s.nextLine();
		int length=word.length();
		
		for(int i=0;i<length;i++) {
			for(int j=i+1;j<=length;j++) {
     System.out.print(word.substring(i, j)+" ");
			}
		}
		s.close();
	}

}
