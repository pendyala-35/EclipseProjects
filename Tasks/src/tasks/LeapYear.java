package tasks;
import java.util.*;

public class LeapYear {
 public static void main(String[] args) {
	  
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Please enter the year");
	 int year=sc.nextInt();
	 
	 if((year%4==0 && year%100!=0)||(year%400==0)) {
		 System.out.println("Given year is leap year");
	 }
	 else {
		 System.out.println("Given year is non-leap year");
	 }
	 sc.close();
}

}
