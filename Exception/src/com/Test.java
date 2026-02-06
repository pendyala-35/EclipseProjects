package com;

public class Test {
	
	public static void main(String[] args) {
		int result=calculate();
		System.out.println(result);
		
	}
	static int  calculate() {
		try {
			int a=10/0;
			return a;
		}
		catch (Exception e) {
		      System.out.println(e);
		      return 0;
		}
		finally {
			System.out.println("Hello");
			//if we are given return in finally it is overriding the return in catch block
			return 2;
		}
		
	}

}
