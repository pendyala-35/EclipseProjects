package com.atm;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {
	
	Scanner input=new Scanner(System.in);
	DecimalFormat moneyFormat= new DecimalFormat("##,###'/-'");
	
	private int accountNumber;
	private String pinNumber;
	private long currentBalance =0;
	private long savingBalance=0;
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber=accountNumber;
	}
	public void setPinNumber(String pinNumber) {
		this.pinNumber=pinNumber;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public String getPinNumber() {
		return pinNumber;
	}
	public long getCurrentBalance() {
		return currentBalance;
	}
	public long getSavingBalance() {
		return savingBalance;
	}
	 public void getCurrentWithdraw() {
		 System.out.println("Please enter the money you want to withdraw from current balance :");
		 long amount=input.nextLong();
         if((getCurrentBalance()-amount) >=0) {
        	 currentBalance=currentBalance-amount;
        	 System.out.println("Available current balance :"+moneyFormat.format(currentBalance));
         }
         else {
        	 System.out.println("Insufficient balance");
         }
		 
	 }
	 public void getCurrentDeposit() {
		 System.out.println("Please enter the monet you want deposit current account :");
		 long amount=input.nextLong();
		 if((getCurrentBalance()+amount) >=0) {
			 currentBalance=currentBalance+amount;
			 System.out.println("Total available current balance :"+ moneyFormat.format(currentBalance));
		 }
		 else {
			 System.out.println("No negative inputs");
		 }
		 
	 }
	 public void getSavingWithdraw() {
		 System.out.println("Please enter the money you want to withdraw from savings balance :");
		 long amount=input.nextLong();
         if((getSavingBalance()-amount) >=0) {
        	 savingBalance=savingBalance-amount;
        	 System.out.println("Available saving balance :"+moneyFormat.format(savingBalance));
         }
         else {
        	 System.out.println("Insufficient balance");
         }
		 
	 }
	 public void getSavingDeposit() {
		 System.out.println("Please enter the monet you want deposit savings account :");
		 long amount=input.nextLong();
		 if((getSavingBalance()+amount )>=0) {
			 savingBalance=savingBalance+amount;
			 System.out.println("Total available savings balance :"+ moneyFormat.format(savingBalance));
		 }
		 else {
			 System.out.println("No negative inputs");
		 }
		 
	 }
	
	

}
