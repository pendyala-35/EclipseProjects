package tasks;

import java.util.Scanner;

public class CalculateBillDiscount {
  public static void main(String[] args) {
	
	  
	  Scanner s=new Scanner(System.in);
	  System.out.println("Do you have premium subscription ?");
	  String premium=s.next();
	  
	  
	  System.out.println("Please tell me how many items you want ?");
	  int items=s.nextInt();
	  
	  int itemCost=1000;
	  int discount=10;
	  
	  String hasSubscription="yes";
	  String noSubscription="no";
	 
	  
	  if((premium.equals(hasSubscription))) {
		  System.out.println("Your total bill is :"+ items*(itemCost-(itemCost/discount)));
		 
	  }
	  else if (premium.equals(noSubscription)) {
		  System.out.println(" Your total bill is  :"+ items*itemCost);
	  }
	  
	  s.close();
	  
	  
}
}
