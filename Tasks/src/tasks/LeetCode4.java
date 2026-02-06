package tasks;

import java.util.Arrays;

public class LeetCode4 {
	public static void main(String[] args) {
		LeetCode4 l=new LeetCode4();
		int arr[]= {3,1,11,3};
	int newArr[]=(l.twoSum(arr, 6));
	System.out.println(Arrays.toString(newArr));
		
	}
	public int[] twoSum(int[] nums, int target) {
        int sum[]=new int[2];
		
		for(int i=0;i<nums.length;i++) {
			for(int j=i+1;j<nums.length;j++) {
				if(nums[i]+nums[j]==target) {
					sum[0]=i;
					sum[1]=j;
				}
				
			}
		}
		return sum;
		
    }

}
