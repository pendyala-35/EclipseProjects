package tasks;

import java.util.*;

public class MenuApplication {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please select the number from the given choice");
		System.out.println("1: Panner Biryani");
		System.out.println("2: Mushroom Biryani");
		System.out.println("3: Vegitable Biryani");
		System.out.println("4: Chicken Biryani");
		System.out.println("5: Egg Biryani");
		
		
		
		int menu=sc.nextInt();
		
		if(menu==1) {
			System.out.println("Your Panner biryani ordered succesfuuly");
		}
		else if(menu==2) {
			System.out.println("Your Mushroom biryani ordered succesfuuly");
		}
		else if(menu==3) {
			System.out.println("Your Vegitable biryani ordered succesfuuly");
		}
		else if(menu==4) {
			System.out.println("Your Chicken biryani ordered succesfuuly");
		}
		else if(menu==5) {
			System.out.println("Your Egg biryani ordered succesfuuly");
		}
		else {
			System.out.println("Invalid input please check and do it again");
		}
		sc.close();
	
	}

}
