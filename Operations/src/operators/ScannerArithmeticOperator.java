package operators;
import java.util.*;
public class ScannerArithmeticOperator {
	
	public static void main(String[] args) {
		
		
		Scanner num1=new Scanner(System.in);
		System.out.println("Please enetr the two numbers");
		int first=num1.nextInt();
		int second=num1.nextInt();
		System.out.println("Please enter the Operator");
        String operator=num1.next();
        
        switch (operator) {
        	case "mul": 
        		System.out.println("Multiplication of given numbers :"+(first*second));
        		break;
        	case "add":
        		System.out.println("Addition of given number :"+(first+second));
        		break;
        	case "div":
        		System.out.println("Division of given number :"+(first+second));
        		break;
        	case "sub":
        		System.out.println("Subtraction of given numbers :"+(first-second));
        		break;
        	case "mod":
        		System.out.println("Module of given number :"+(first%second));
        		break;
        		default :
        			System.out.println("Given operator is wrong");
        	
        	
        }
        num1.close();
	}

}
