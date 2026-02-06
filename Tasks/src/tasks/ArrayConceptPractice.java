package tasks;

import java.util.Scanner;

public class ArrayConceptPractice {
	
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Please enter the number of students :");
		int size=s.nextInt();
		
		ArrayConceptPractice a=new ArrayConceptPractice();
		a.studentMarks(size);
	}
		
		
		void studentMarks(int size) {
			double marks[]=new double[size];
			   for(int i=0;i<size;i++) {
				  Scanner s=new Scanner(System.in);
				  System.out.println("Please enter the marks of student "+i+" :");
				  marks[i]=s.nextDouble();
				  System.out.println(marks[i]);
			   }
		}
	}


