package tasks;

import java.util.Scanner;

public class HcfOfGivenNumbers {
	
	//here we are writing this code to find the HCF given two numbers
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the numbers");
		int num1=s.nextInt();
		int num2=s.nextInt();
		HcfOfGivenNumbers h=new HcfOfGivenNumbers();
		int result=h.HcfMethod(num1, num2);
		System.out.println("The HCF of given numbers is :"+result);
		
	}
		
		int HcfMethod(int num1,int num2) {
			int largeFactor=(num1<num2?num1:num2);
			
			while(true) {
				if(num1%largeFactor==0 && num2%largeFactor==0) {
					break;
				}
				largeFactor--;
				
			}
			return largeFactor;
			
			
		}
	}
