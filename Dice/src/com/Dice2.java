package com;

import java.util.Random;
import java.util.Scanner;

public class Dice2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int num = 10, total = 0;
		while (num == 10) {
			System.out.println("Please enter the number");
			int input = scanner.nextInt();
			if (input == 10) {
				num = input;
			} else {
				break;
			}

			Random random = new Random();
			int iteration = random.nextInt(1, 6);
			System.out.println(iteration);
			if (iteration != 1) {
				total += iteration;
			} else {
				break;
			}
		}

		System.out
				.println("Now the Dice count is 1 or input is not 10. Hence it stoped and your total score :" + total);
		scanner.close();
	}

}
