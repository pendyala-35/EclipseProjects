package tasks;
import java.util.Scanner;


public class Table {
	
	//Multiplication Table 
	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number");
		int num=s.nextInt();
		
		for(int i=1;i<=20;i++) {
			System.out.println(i+"x"+num+"="+(i*num));
		}
		s.close();
	}
}

