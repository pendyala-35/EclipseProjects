package tasks;

import java.util.Scanner;

public class LcmOfTwoNumbers {
	
	//Here we are writing this code to find the LCM of given two numbers
	public static void main(String[] args) {
	
	
	Scanner sc=new Scanner(System.in);
   System.out.println("Please enter the two numbers :");
   int num1=sc.nextInt();
   int num2=sc.nextInt();
   
   int ans=(num1>num2?num1:num2);
   
   while(true) {
	   if(ans%num1==0&&ans%num2==0) {
		   break;
	   }
	   ans++;
   }
  System.out.println("The LCM of given two numbers is  :"+ ans);
  sc.close();

	}
	
	}