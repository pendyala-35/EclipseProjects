package condtions;

import java.util.Scanner;

public class Practice1 {
public static void main(String[] args) {
	  
	
	Scanner s=new Scanner(System.in);
	System.out.println("Enter Marks :");
	int marks=s.nextInt();
	
	if(marks>50 && marks<=100) {
		System.out.println("You are passed");
		if(marks>=90) {
			System.out.println("Grade A");
		}
		else if(marks>=75) {
			System.out.println("Grade B");
		}
		else if(marks >=50) {
			System.out.println("Grade C");
		}
	}
	else {
		System.out.println("You are failed");
	}
	s.close();
}
}
