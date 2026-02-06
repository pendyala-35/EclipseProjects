package condtions;

import java.util.Scanner;

public class IfElse {
  public static void main(String[] args) {
	
	  
	 Scanner s=new Scanner(System.in);
	 System.out.println("Please enter the number");
	 int num=s.nextInt();
	 
	 if(num%2==0) {
		 System.out.println("Given number is even");
	 }
	 else {
		 System.out.println("Given number is odd");
	 }
	 s.close();
}
}
