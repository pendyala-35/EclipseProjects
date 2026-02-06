package com.collections;

import java.security.KeyStore.Entry;
import java.util.*;

public class MapClass {
	public static void main(String[] args) {
//Creation		
		Map<Integer, String> map=new Hashtable<>();
		
//Addition		
		map.put(533223, "Kothapeta");
		map.put(533229, "Palivela");
		map.put(125458, "Amalapuram");
		System.out.println(map);
		System.out.println("----------------------------");
		
//Retrieval		
		//For getting key values here we are using KeySet method
		 Set<Integer> key= map.keySet();
		 for (Integer keys : key) {
			System.out.println(keys);
		}
		 System.out.println("----------------------------");
		//For getting values from Map we have a method called values()
		Collection<String> value= map.values();
		for (String values : value) {
			System.out.println(values);
		}
		System.out.println("----------------------------");
		
		//Retrieve value from key in maps
		System.out.println(map.get(533229));
		//If the key is not matching the given source it will print null
		System.out.println(map.get(123345));
		System.out.println("------------------------------");
		

		//for getting both key and values
		for(Integer keys1: key) {
			System.out.println(keys1+">>>>>>>>>>>"+map.get(keys1));
		
	       }
		System.out.println("------------------------------");
//Deletion 
		System.out.println(map);
		map.remove(533223);
		//map.remove(533223,"Kothapeta");
		System.out.println(map);
		System.out.println("------------------------------");
		
//Retrieve
		System.out.println(map.containsKey(533229));
		System.out.println(map.containsKey(543229));
		System.out.println(map.containsValue("Kothapeta"));
		System.out.println(map.containsValue("Palivela"));
		System.out.println("-------------------------------");
		
//update
		System.out.println(map);
		map.put(533229, "Kothapeta");
		System.out.println(map);
		map.putIfAbsent(533223, "Palivela");
		System.out.println(map);
		//Here it is not adding as it already existed
		map.putIfAbsent(533223, "Palivela");
		System.out.println(map);
		map.replace(533223, "Kothapeta");
		System.out.println(map);
		
		
		//In key set only we have keys but in entry set we have key and values
		Set<java.util.Map.Entry<Integer, String>> entries=  map.entrySet();
		for(java.util.Map.Entry<Integer, String> entry:entries) {
			Integer key1=entry.getKey();
			String value1=entry.getValue();
			System.out.println(key1+"-->"+value1);
			
		}
	}
}
