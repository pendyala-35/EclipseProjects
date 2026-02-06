package tasks;

import java.util.Scanner;

public class ArmstrongNumber {
	
	// Armstrong Number
	
	public static void main(String[] args) {
		
		 Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the number");
		 int num=s.nextInt();
		 
		 int temp=num;
		 int sum=0;
		while(temp>0) {
			int r=temp%10;
			temp=temp/10;
		     sum= sum+r*r*r;
		}
		
		if(sum==num) {
			System.out.println("Given number is Armstrong number");
		}
		else {
			System.out.println("Non Armstrong number");
		}
		 
		
		 
		 
		 
		 
		 s.close();
		
}

}
