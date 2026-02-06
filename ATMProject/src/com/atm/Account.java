package com.atm;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {
	
	private int accountNumber;
	private String pinNumber;
	private double currentBalance=0;
	private double savingsBalance=0;
	
	Scanner input=new Scanner(System.in);
	DecimalFormat moneyFormat=new DecimalFormat("###,##0.00'/-'");
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber=accountNumber;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public String getPinNumber() {
		return pinNumber;
	}
	public void setPinNumber(String pinNumber) {
		this.pinNumber = pinNumber;
	}
	public double getCurrentBalance() {
		return currentBalance;
	}
	public double getSavingsBalance() {
		return savingsBalance;
	}
	
	public double currentWithdraw(double amount) {
		currentBalance=currentBalance-amount;
		return currentBalance;
	}
	public double savingWthDraw(double amount) {
		savingsBalance=savingsBalance-amount;
		return savingsBalance;
	}
	public double currentDeposit(double amount) {
		currentBalance=currentBalance+amount;
		return currentBalance;
	}
	public double savingDeposit(double amount) {
		savingsBalance=savingsBalance+amount;
		return savingsBalance;
	}
	
	public void getCurrentWithedrawInput() {
		System.out.println("Please enter the amount you want to withdraw :"+"\n");
		double amount=input.nextDouble();
		if(currentBalance-amount>=0) {
			currentWithdraw(amount);
			System.out.println("Current account balance after withdraw :"+ moneyFormat.format(getCurrentBalance()));
		}else
		System.out.println("No negative money is allowed");
	
		
		
	}
	public void getSavingWithdrawInput() {
		System.out.println("Please enter the amount you want to withdraw :"+"\n");
		double amount=input.nextDouble();
		if(savingsBalance-amount>=0) {
			savingWthDraw(amount);
			System.out.println("Current account balance after withdraw :"+ moneyFormat.format(getSavingsBalance()));
		}else
		System.out.println("No negative money is allowed");
		
		
	}
	public void getCurrentDepositInpit() {
		System.out.println("Please enter the amount you want to deposit :"+"\n");
		double amount=input.nextDouble();
		if(currentBalance+amount>=0) {
			currentDeposit(amount);
			System.out.println("Current account balance after deposit :"+ moneyFormat.format(getCurrentBalance()));
		}else
		System.out.println("No negative money is allowed");
		
	}
	public void getSavingDepositInput() {
		System.out.println("Please enter the amount you want to deposit :"+"\n");
		double amount=input.nextDouble();
		if(savingsBalance+amount>=0) {
			savingDeposit(amount);
			System.out.println("Current account balance after deposit :"+ moneyFormat.format(getSavingsBalance()));
		}else
		System.out.println("No negative money is allowed");
		
	}

}
