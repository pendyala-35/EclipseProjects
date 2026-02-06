package com;

import java.util.Random;
import java.util.Scanner;

public class DiceGame {
	public static void main(String[] args) {
		//This is Scanner object 
		Scanner scanner = new Scanner(System.in);
        
		//local variable declaration 
		int num = 10, total = 0;
		//Here I am using while loop because I don't know the iteration count
		while (num == 10) {
			System.out.println("Please enter the number");
			System.out.println("If the Number is 10 then only dice will throw orelse it will stop the game");
			int input = scanner.nextInt();
			//Here I have taken another condition, if the input is not 10 it should stop here
			if (input == 10) {
				num = input;
			} else {
				break;
			}

			Random random = new Random();
			//Here in Randomizer we are given inputs/parameters as 1 and 6 so it will take values from 1-6.
			int iteration = random.nextInt(1, 6);
			System.out.println("Current throw dice count :"+iteration);
			//Here we are taken a condition like if the dice/random value is not equal to 1 then only it count calculate total.
			if (iteration != 1) {
				total += iteration;
			} else {
				break;
			}
		}

		System.out.println("Now the Dice count is 1 or input is not 10. Hence it stoped and your total score :" + total);
		scanner.close();
	}

}
