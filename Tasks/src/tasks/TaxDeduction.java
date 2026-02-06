package tasks;
  import java.util.*;
public class TaxDeduction {
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("Please enter your salary :");
		int salary=s.nextInt();
		
		if(salary <= 250000 && salary>=0) {
			System.out.println("Total tax need to be paid :"+ "No Tax");
		}
		else if(salary>250000 && salary<=500000) {
			System.out.println("Total tax need to be paid :"+ salary*0.05);
		}
		else if(salary>500000 && salary<1000000) {
			System.out.println("Total tax need to be paid :"+ salary*0.2);
		}
		else if(salary>=1000000){
			System.out.println("Total tax need to be paid :"+ salary*0.3);
		}
		else {
			System.out.println("Please enter salary in +ve numbers");
		}
		s.close();
	}

}
