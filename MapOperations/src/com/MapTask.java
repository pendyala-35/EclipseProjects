package com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MapTask {
	
	public static void main(String[] args) {
		
		ArrayList<Character> chars=new ArrayList<>(Arrays.asList('A','A','A','A','A','A','B','c','A','B'));
		
		Map<Character, Integer> map=new HashMap<>();
		
		for(Character ch: chars) {
			if(!map.containsKey(ch)) {
				map.put(ch, 1);
			}
			else {
				int count=map.get(ch);
				map.put(ch, count+1);
			}
		}
		System.out.println(map);
	}

}
