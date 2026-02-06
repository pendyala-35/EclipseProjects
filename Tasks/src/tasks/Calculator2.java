package tasks;

import java.util.Scanner;

public class Calculator2 {
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the operator");
		String operatoe=s.nextLine();
		System.out.println("Please enter the numbers");
		int num=s.nextInt();
		int num1=s.nextInt();
		
		switch(operatoe) {
		case "+":
			System.out.println("Addition of given two numbers is :"+(num+num1));
			break;
		case "-": 
			System.out.println("Subtraction of given two numbers :"+(num-num1));
		    break;
		case "/":
			System.out.println("Division of given two numbers :"+(num/num1));
			break;
		case "*":
			System.out.println("Multiplication of given two numbers :"+(num*num1));
			break;
		default:
				System.out.println("Given input is wrong");
				break;
		}
		
		s.close();
		
	}

}
