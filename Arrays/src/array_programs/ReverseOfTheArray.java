package array_programs;

import java.util.Arrays;

public class ReverseOfTheArray {

	public static void main(String[] args) {
		ReverseOfTheArray r=new ReverseOfTheArray();
		int[] arr= {5,4,3,2,1};
		r.reverseArray(arr);
		
	}
	
	void reverseArray(int[] arr) {
		
		int rev[]=new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			rev[j]=arr[i];
			j++;
		}
		System.out.println(Arrays.toString(rev));
	}
	
	
}