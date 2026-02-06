package com.atm;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu extends Account {
	
	Scanner input=new Scanner(System.in);
	DecimalFormat moneyFormat= new DecimalFormat("##,###'/-'");
	
	Map<Integer,String> data=new HashMap<Integer, String>();
	
	public void login() {
		   int x=1;
		do {
			try {
		data.put(965234, "0135");
		data.put(994940, "1234");
		
		System.out.println("Welcome to the ATM");
		System.out.println("Please enter your account number");
		      setAccountNumber(input.nextInt());
		      
		System.out.println("Please enter yor pin number"); 
		      setPinNumber(input.next());
		      x=2;
			}
			catch(Exception e){
				System.out.println("Please provide the valid input"+"\n");
				x=2;
			}
			for(Map.Entry<Integer, String> entry: data.entrySet()){
				if(entry.getKey()==getAccountNumber() && entry.getValue().equals(getPinNumber())) {
					getAccount();
				}
			}
			System.out.println("Given account details are not correct please try again with correct input"+"\n");
			
		}while(x==1);
		
	}
	public void getAccount() {
		System.out.println("Please choose the below type :");
		System.out.println("Type 1: CurrentAccount");
		System.out.println("Type 2: SavingsAccount");
		System.out.println("Type 3: Exit");
		System.out.println("Your choice");
		
		int selection=input.nextInt();
		
		switch (selection){
		case 1: 
			getCurrentAccount();
			break;
		case 2:
			getSavingsAccount();
			break;
		case 3:
			System.out.println("Thanks for using the ATM");
			break;
			default :
				System.out.println("Please select the correct input type :");
				getAccount();
                break;
		}
		
	}
	public void getCurrentAccount() {
		System.out.println("Please choose the below type :");
		System.out.println("Type 1: Current Balance");
		System.out.println("Type 2: Current withDraw");
		System.out.println("Type 3: Current Deposit");
		System.out.println("Type 4: Exit");
		System.out.println("Your choice");
		int selection=input.nextInt();
		
		switch (selection) {
		case 1: 
			System.out.println("Total available Current balance :"+ moneyFormat.format(getCurrentBalance()));
			getAccount();
			break;
		case 2:
			getCurrentWithdraw();
			getAccount();
			break;
		case 3:
			getCurrentDeposit();
			getAccount();
			break;
		case 4:
			System.out.println("Thanks for using the ATM");
			break;
		default:
			System.out.println("Please selct the correct type");
			getAccount();
			break;
		}
		
	}
	public void getSavingsAccount() {
		System.out.println("Please choose the below type :");
		System.out.println("Type 1: Savings Balance");
		System.out.println("Type 2: Savings withDraw");
		System.out.println("Type 3: Savings Deposit");
		System.out.println("Type 4: Exit");
		System.out.println("Your choice");
		int selection=input.nextInt();
		
		switch (selection){
		case 1: 
			System.out.println("Total available savnings balance :"+ moneyFormat.format(getSavingBalance()));
			getAccount();
			break;
		case 2:
			getSavingWithdraw();
			getAccount();
			break;
		case 3:
			getSavingDeposit();
			getAccount();
			break;
		case 4:
			System.out.println("Thanks for using the ATM");
			break;
		default:
			System.out.println("Please selct the correct type");
			getAccount();
			break;
		}
		
	}

}
