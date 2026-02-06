package tasks;

import java.util.Scanner;

public class Calculator {
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		
		System.out.println("Which operation do you want to perform?");
		String operator=s.nextLine();
		System.out.println("Please enter the numbers");
		int num1=s.nextInt();
		int num2=s.nextInt();
	
	
		
		switch (operator) {
		case "+":
			System.out.println("Addition of given two numbers :"+ num1+num2);
			break;
		case "-":
			System.out.println("Subtraction of given two numbers :"+(num1-num2));
			break;
		case "/":
			System.out.println("Division of given two numbers :"+(num1/num2));
			break;
		case "*":
			System.out.println("Multiplication of given two numbers :"+(num1*num2));
			break;
		case "%":
			System.out.println("Modulo of given numbers :"+(num1%num2));
			break;
			default :
				System.out.println("Invalid inputs");
				break;
			
		}
		s.close();
	}

}
