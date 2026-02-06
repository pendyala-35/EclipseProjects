package tasks;

import java.util.Scanner;

public class MenuApplication2 {
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please select the number from the given choice");
		System.out.println("1: Panner Biryani");
		System.out.println("2: Mushroom Biryani");
		System.out.println("3: Vegitable Biryani");
		System.out.println("4: Chicken Biryani");
		System.out.println("5: Egg Biryani");
		int menu=sc.nextInt();
		
		switch (menu) {
		case 1:
			System.out.println("Your Panner Biryani ordered successfully");
			break;
		case 2:
			System.out.println("Your Mushroom Biryani ordered successfully");
			break;
		case 3:
			System.out.println("Your Vegitable biryani ordered successfully");
			break;
		case 4:
			System.out.println("Your Chicken Biryani ordered successfully");
			break;
		case 5:
			System.out.println("Your Egg biryani ordered successfully");
			break;
			default:
				System.out.println("Your input is invalid");
				break;
			
		}
		
		
		
		
		sc.close();
	}

}
