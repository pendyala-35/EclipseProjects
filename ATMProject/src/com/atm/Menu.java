package com.atm;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu extends Account{

	int selection;
	Scanner input=new Scanner(System.in);
	DecimalFormat moneyFormat=new DecimalFormat("###,##0.00'/-'");
	
	
	HashMap<Integer, String> data=new HashMap<>();
	
	public void login() {
		int x=1;
		do {
			try {
				data.put(965234, "0135");
				data.put(994940, "1234");
				
				System.out.println("Welcome to the ATM");
				System.out.println("Please provide the account number");
				setAccountNumber(input.nextInt());
				
				System.out.println("Please enter your pin"+"\n");
				setPinNumber(input.next());
				x=2;
			}catch (Exception e) {
				System.out.println("Given details invalid, please provide in number format only"+"\n");
				x=2;
			}
			for(Map.Entry<Integer, String> entry: data.entrySet()) {
				if(entry.getKey()==getAccountNumber() && entry.getValue().equals(getPinNumber())){
					getAccount();
				}else {
				System.out.println("\n"+"Please provide the correct details"+"\n");
				}
			}
			
		
		}while(x==1);
	}
	public void getAccount() {
		
		System.out.println("Please select the value from the below sections"+"\n");
		System.out.println("Type :1 Current account");
		System.out.println("Type :2 Saving Account");
		System.out.println("Type :3 Exit");
		System.out.println("Choice :");
		
		selection=input.nextInt();
		
		switch (selection) {
		case 1: 
			getCurrent();
			break;
		case 2:
			getSaving();
			break;
		case 3:
			System.out.println("Thanks for using the ATM");
			break;
			default :
				System.out.println("Please select the correct section");
				getAccount();
				break;
		}
		
	}
	
	public void getCurrent() {
		System.out.println("Please select the required field");
		System.out.println("Type 1: View Balance");
		System.out.println("Type 2: Withdraw");
		System.out.println("Type 3: Deposit");
		System.out.println("Type 4: Exit");
		System.out.println("Choice :");
		
		selection=input.nextInt();
		switch (selection) {
		case 1: 
			System.out.println("The current account balance :"+ moneyFormat.format(getCurrentBalance())+"\n");
			getAccount();
			break;
		case 2:
			getCurrentWithedrawInput();
			getAccount();
			break;
		case 3:
			getCurrentDepositInpit();
			getAccount();
			break;
		case 4:
			System.out.println("Thanks for using ATM");
			break;
		default:
			System.out.println("Please select the correct field from given list");
			getAccount();
			break;
		}
		
	}
	public void getSaving() {
		System.out.println("Please select the required field");
		System.out.println("Type 1: View Balance");
		System.out.println("Type 2: Withdraw");
		System.out.println("Type 3: Deposit");
		System.out.println("Type 4: Exit");
		System.out.println("Choice :");
		
		selection=input.nextInt();
		switch (selection) {
		case 1: 
			System.out.println("The current account balance :"+ moneyFormat.format(getSavingsBalance())+"\n");
			getAccount();
			break;
		case 2:
			getSavingWithdrawInput();
			getAccount();
			break;
		case 3:
			getSavingDepositInput();
			getAccount();
			break;
		case 4:
			System.out.println("Thanks for using ATM");
			break;
		default:
			System.out.println("Please select the correct field from given list");
			getAccount();
			break;
		}
		
	}
	
}
