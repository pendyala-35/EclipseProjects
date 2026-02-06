package com.edureka.atm;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {
	
Scanner input=new Scanner(System.in);
	
	DecimalFormat moneyFormat=new DecimalFormat("###,##0.00'/-'");
	
	private int accountNumber;
	
	private String pinNumber;
	
	private double savingBalance=0;
	
	private double checkingBalance=0;
	
	

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
		//return accountNumber;
	}

	public String getPinNumber() {
		return pinNumber;
	}

	public void setPinNumber(String pinNumber) {
		this.pinNumber = pinNumber;
		//return pinNumber;
	}
	
	public double getCheckingBalance() {
		return checkingBalance;
	}
	
	public double getSavingsBalance() {
		return savingBalance;
	}
	
	public double calcCheckingWithdraw(double amount) {
		checkingBalance=(checkingBalance-amount);
		return checkingBalance;
	}
    public double calcSavingWithdraw(double amount) {
    	savingBalance=(savingBalance-amount);
    	return savingBalance;
    }
    
    public double calcCheckingDeposit(double amount) {
    	checkingBalance=(checkingBalance+amount);
    	return checkingBalance;
    }
    public double calcSavingDeposit(double amount) {
    	savingBalance=(savingBalance+amount);
    	return savingBalance;
    }
    public void getCheckingWithdrawInput() {
    	System.out.println("Checking account Balance "+moneyFormat.format(checkingBalance));
    	System.out.println("Amount u want to withdraw from checking account : ");
    	double amount=input.nextDouble();
    	if(checkingBalance-amount>=0) {
    		calcCheckingWithdraw(amount);
    		System.out.println("New Checking Balance :"+ moneyFormat.format(checkingBalance));
    	}
    	else {
    		System.out.println("Balance cannot be negative."+ "\n");
    	}
    	
     }
    
    public void getSavingWithdrawInput() {
    	System.out.println("Saving account Balance "+moneyFormat.format(savingBalance));
    	System.out.println("Amount u want to withdraw from saving account : ");
    	double amount=input.nextDouble();
    	if(savingBalance-amount>=0) {
    		calcSavingWithdraw(amount);
    		System.out.println("New saving Balance :"+ moneyFormat.format(savingBalance));
    	}
    	else {
    		System.out.println("Balance cannot be negative."+ "\n");
    	}
    	
    	
    }
    public void getCheckingDepositInput() {
    	System.out.println("Checking account Balance "+moneyFormat.format(checkingBalance));
    	System.out.println("Amount u want to deposit from checking account : ");
    	double amount=input.nextDouble();
    	if(checkingBalance+amount>=0) {
    		calcCheckingDeposit(amount);
    		System.out.println("New Checking Balance :"+ moneyFormat.format(checkingBalance));
    	}
    	else {
    		System.out.println("Balance cannot be negative."+ "\n");
    	}
    	
    }
    public void getSavingDepositInpit() {
    	System.out.println("Checking account Balance "+moneyFormat.format(savingBalance));
    	System.out.println("Amount u want to deposit from savings account : ");
    	double amount=input.nextDouble();
    	if(savingBalance+amount>=0) {
    		calcSavingDeposit(amount);
    		System.out.println("New Checking Balance :"+ moneyFormat.format(savingBalance));
    	}
    	else {
    		System.out.println("Balance cannot be negative."+ "\n");
    	}
    	
    }
}
