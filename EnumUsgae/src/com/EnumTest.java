package com;

public class EnumTest {
	public static void main(String[] args) {
		
		Day monday=Day.Monday;
		System.out.println(monday);
		
		StatusCodes success=StatusCodes.SUCCESS;
		System.out.println(success.getCode());
	}

}
