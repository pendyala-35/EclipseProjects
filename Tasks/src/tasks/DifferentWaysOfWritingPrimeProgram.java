package tasks;

import java.util.Scanner;

public class DifferentWaysOfWritingPrimeProgram {
	
	public static void main(String[] args) {
		
		DifferentWaysOfWritingPrimeProgram d=new DifferentWaysOfWritingPrimeProgram();
		Scanner s=new Scanner(System.in);
		System.out.println("Please provide the number input");
		
		long num=s.nextInt();
		d.prime1(num);
		d.prime2(num);
		d.prime3(num);
		d.prime4(num);
		d.prime5(num);
		s.close();
		
	}
	void prime1(long a)
	{
		
		int count=0;
		//In java currentTimeMillis is an pre-defined one we can use by creating a long type variable
		long startTime=System.currentTimeMillis();
		for(int i=1;i<=a;i++) {
			
			if(a%i==0) {
				count++;
			}
		}
		long endtime= System.currentTimeMillis();
		if(count==2) {
			System.out.println("case 1:Prime");
		}else {
			System.out.println("case 1:Non Prime");
		}
		long totalTimeTaken=endtime-startTime;
		System.out.println("Total time taken :"+totalTimeTaken);
	}
	void prime2(long a) {
		int count=0;
		for(int i=2;i<=a;i++) {
			if(a%i==0) {
				count++;
			}
		}
		if(count==1) {
			System.out.println("case 2:Prime");
		}else {
			System.out.println("case 2:Non Prime");
		}
		
		
	}
	void prime3(long a) {
		if(a>1) {
			int count=0;
			for(int i=2;i<a;i++) {
				if(a%i==0) {
				count++;
			}
		}
			if(count==0) {
				System.out.println("case 3:Prime");
			}else {
				System.out.println("case 3:Non Prime");
			}
		}
		else {
			System.out.println("case 3:Non-Prime");
		}
		
	

}
	void prime4(long num) {
		if(num>1) {
			int count=0;
			for(int i=2;i<=num/2;i++) {
				if(num%i==0) {
				count++;
			}
		}
			if(count==0) {
				System.out.println("case 5:Prime");
			}else {
				System.out.println("case 5:Non Prime");
			}
			
		}
		else {
			System.out.println("case 5:Non-prime");
		}
		
	}
	void prime5(long num) {
		long startTime=System.currentTimeMillis();
		if(num>1) {
			int count=0;
			for(int i=2;i<= Math.sqrt(num);i++) {
				if(num%i==0) {
				count++;
			}
		}
			if(count==0) {
				System.out.println("case 5:Prime");
			}else {
				System.out.println("case 5:Non Prime");
			}
			
		}
		else {
			System.out.println("Case 5:non Prime");
		}
		long endTime=System.currentTimeMillis();
		System.out.println("Total time taken :"+(endTime-startTime));
		}
}
