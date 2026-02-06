package leetcodes;

import java.util.Arrays;

public class Leetcode1 {
	
	public static void main(String[] args) {
		int[] arr= {1,2,4,5,6,6,9};
		System.out.println(Arrays.toString(plusOne(arr)));
		
	}
	
	static int[] plusOne(int[] digits) {
		int n=digits.length-1;
		
		for(int i=n;i>=0;i--) {
			if(digits[i]<9) {
				digits[i]+=1;
				return digits;
			}else {
			digits[i]=0;
			}
		}
		return digits;
	}

}
