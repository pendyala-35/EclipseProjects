package loops;

import java.util.Scanner;

public class Table5 {
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number");
		
		int num=s.nextInt();
		
		for(int i=1;i<=20;i++) {
			System.out.println(i+" x "+num+"= "+i*num);
		}
		s.close();
		
	}

}
