package array_programs;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice2 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);

	
	int num[]= {1,2,3};
	 
//	for(int i=0;i<num.length;i++) {
//		System.out.println("Please enter the number");
//		num[i]=s.nextInt();
		
//	}
    System.out.println(Arrays.toString(num));
	System.out.println(num.length);
	System.out.println(num[10*3-28]);
s.close();
}
}