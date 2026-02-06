package com.edureka.atm;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OptionMenu extends Account{
	
	Scanner menuInput=new Scanner(System.in);
	


	
	HashMap<Integer, String> data=new HashMap<>();
	
	
	//Validate login information account number and pin
	public void login(){
		int x=1;
		do {
			try {
				data.put(994940, "1234");
				data.put(123456, "1234");
				data.put(965234, "0135");
				
				System.out.println("Welcome to the ATM project");
				
				System.out.println("Please eneter your account number");
				setAccountNumber(menuInput.nextInt());
				
				System.out.println("Please enter the pin  number");
				setPinNumber(menuInput.next());
				
			}catch (Exception e) {
				System.out.println("\n"+"Invalid character(s).only numbers."+"\n");
				x=2;
			}
			for(Map.Entry<Integer, String> entry: data.entrySet()) {
				if(entry.getKey()==getAccountNumber()&& entry.getValue().equals(getPinNumber())) {
					getAccountType();
				}
				
			} 
			System.out.println("\n"+ "Given Account details are wrong."+"\n");
		}while (x==1);
		
		
		
	}
	
	
	/* Display account type menu with selection */
			
	public void getAccountType() {
		System.out.println("Select the option you want to access:");
		System.out.println("Type 1: Checking Account");
		System.out.println("Type 2: Saving Account");
		System.out.println("Type 3: Exit");
		System.out.println("Choice :");
		
		  selection=menuInput.nextInt();
		  
		  switch (selection) {
		case 1: {
			getChecking();
			break;
		}
		case 2: {
			getSaving();
			break;
		}
		case 3: {
			System.out.println("Thank you for using ATM bye.");
			break;
		}
		default:
			System.out.println("\n"+" Invalid Choice. "+"\n");
			getAccountType();
		}
	}
	public void  getChecking() {
		System.out.println("Checking account:");
		System.out.println("Type 1: View Balance");
		System.out.println("Type 2: Withdrawl ");
		System.out.println("Type 3: Money Deposit ");
		System.out.println("Type 4: Exit");
		System.out.println("Choice :");
		
	      selection = menuInput.nextInt();
	      
	      switch (selection) {
		case 1: 
			System.out.println("Checking account balance: "+ moneyFormat.format(getCheckingBalance()));
		    getAccountType();
		    break;
		case 2: 
			getCheckingWithdrawInput();
		    getAccountType();
		    break;
		case 3: 
			getCheckingDepositInput();
		    getAccountType();
		    break;
		case 4:
			System.out.println("Thank you for using ATM bye.");
			break;
		
		default:
			System.out.println("\n"+" Invalid Choice. "+"\n");
			getChecking();
	      }
	}
	public void getSaving() {
		System.out.println("Checking account:");
		System.out.println("Type 1: View Balance");
		System.out.println("Type 2: Withdrawl ");
		System.out.println("Type 3: Money Deposit ");
		System.out.println("Type 4: Exit");
		System.out.println("Choice :");
		
	    selection = menuInput.nextInt();
	      
	      switch (selection) {
		case 1: 
			System.out.println("Checking account balance: "+ moneyFormat.format(getSavingsBalance()));
		    getAccountType();
		    break;
		case 2: 
			getCheckingWithdrawInput();
		    getAccountType();
		    break;
		case 3: 
			getCheckingDepositInput();
		    getAccountType();
		    break;
		case 4:
			System.out.println("Thank you for using ATM bye.");
			break;
		
		default:
			System.out.println("\n"+" Invalid Choice. "+"\n");
			getChecking();
		}
	      
	}
	int selection;
	
	

}
