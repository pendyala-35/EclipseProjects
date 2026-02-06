package tasks;

import java.util.Scanner;

public class TaskForPrime {
	//Prime Numbers Between 1 and N
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number");
		int num=s.nextInt();
		TaskForPrime t=new TaskForPrime();
	
	
	for(int i=1;i<=num;i++) {
		int result=t.isPrime(i);
		if(result!=0) {
		System.out.print(result+" ");
		}
	}
	s.close();
}
		int isPrime(int num) {
			int count=0;
			int prime = 0;
			for(int i=2;i<=num;i++) {
				if(num%i==0) {
					count++;
					}
				}
			if(count==1) {
				prime=num;
			}
			return prime;
		}
		

	}


