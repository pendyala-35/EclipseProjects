package leetcodes;

import java.util.Arrays;

public class PlusOne66 {
	public static void main(String[] args) {
		PlusOne66 p=new PlusOne66();
		int[] digits= {9,8,7,6,5,4,3,2,1,0};
		int[] result=p.plusOne(digits);
		System.out.println(Arrays.toString(result));
	}
	
//	Input: digits = [1,2,3]
//			Output: [1,2,4]
//			Explanation: The array represents the integer 123.
//			Incrementing by one gives 123 + 1 = 124.
//			Thus, the result should be [1,2,4].
	
	
	 public int[] plusOne(int[] digits) {
		      long sum=0;int j=0,rounds=digits.length-1;
		 for(int i=0;i<digits.length;i++) {
			    sum= sum+digits[i];
			    if(rounds>0) {
			    	  sum=sum*10;
			    	  rounds--;
			    }
		 }
		 sum=sum+1;
		 long temp=sum;
	     while(temp>0) {
	    	 temp=temp/10;
	    	 j++;
	     }
		 
		 int[] result=new int[j];
		 int k=(result.length)-1;
		 while(sum>0) {
			 result[k]=(int) (sum%10);
			 sum=sum/10;
			 k--;
		 }
		 
		return result;
	        
	    }

}
