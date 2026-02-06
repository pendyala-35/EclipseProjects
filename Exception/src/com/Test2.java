package com;

public class Test2 {
	public static void main(String[] args) {
		int result=calculate();
		System.out.println(result);
		
		
		
	}
	static int calculate() {
		try {
			int num=10/0;
			return num;
		}
		catch (Exception e) {
			System.out.println(e);
			return 0;
		}
		finally {
			System.out.println("Hello");
		}
		
	}

}
