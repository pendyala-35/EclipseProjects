package com;

import java.util.HashSet;
import java.util.Iterator;

public class SetIOperation {
	
	public static void main(String[] args) {
		
		HashSet<Integer> nums=new HashSet<Integer>();
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(20);//it will take duplicate butwon't consider
		
		System.out.println(nums);
		
		
		for(Integer num:nums) {
			System.out.println(num);
		}
		
		System.out.println("------------------------------");
		Iterator<Integer> iterator=nums.iterator();
		while(iterator.hasNext()){
			System.out.println(iterator.next());
		}
	}

}
