package operators;

import java.util.*;

public class PracticeArithmetic {
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
	    System.out.println("Please enter the numbers");
	    int num1=s.nextInt();
	    int num2=s.nextInt();
	    System.out.println("Please provide the operator");
	    String operator=s.next();
	    
	    switch (operator) {
	    case "+":
	    	System.out.println("Addition of given two numbers is :"+(num1+num2));
	    	break;
	    case "-":
	    	System.out.println("Subtraction of given two numbers is :"+(num1-num2));
	    	break;
	    case "/":
	    	System.out.println("Division of given two numbers is :"+(num1/num2));
	    	break;
	    case "*":
	    	System.out.println("Mutliplication of given two numbers is :"+(num1*num2));
	    	break;
	    case "%":
	    	System.out.println("Modulo of given two numbers is :"+ (num1%num2));
	    	break;
	    	default :
	    		System.out.println("Given operator is incorrect");
	    }
	    s.close();
	}

}
