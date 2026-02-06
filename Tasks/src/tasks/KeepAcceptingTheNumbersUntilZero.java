package tasks;

import java.util.Scanner;

public class KeepAcceptingTheNumbersUntilZero {
	
	//Keep Accepting Numbers Until Zero is Entered
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the number");
		 int num=s.nextInt();
		 int sum=0;
		 while(num!=0) {
			 sum=sum+num;
			 System.out.print(sum+" ");
			  num=s.nextInt();
			
		 }
		 System.out.println("Result :"+sum);
		 
		 s.close();
	}

}
