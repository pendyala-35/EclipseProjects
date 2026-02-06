package com;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapOperation {
	
	public static void main(String[] args) {
		
		HashMap<String, Integer> hashMap=new HashMap<>();
		hashMap.put("Maths", 89);
		hashMap.put("English", 44);
		hashMap.put("Hindi", null);
		hashMap.put("english", 77);
		hashMap.put(null, null);
		hashMap.put("social", null);
		hashMap.put(null, 2);
		//calling using key 
		System.out.println(hashMap.get("Maths"));
		
		//calling using value 
		//If we calling the value or key having null value it will gives null
	    System.out.println(hashMap.get(89));
	    
	    
	    //it will check if the key is present or not
	    System.out.println(hashMap.containsKey("english"));
	    
	    //for removing the key value pair
	    hashMap.remove("Hindi");
	    
	    //for getting key values
	    System.out.println(hashMap.keySet());
	    
	    //for getting values
	    System.out.println(hashMap.values());
	    
	    
	    System.out.println("---------------------");
	    
	    for(Map.Entry<String, Integer> entry: hashMap.entrySet()) {
	    System.out.println(entry.getKey()+ " : "+ entry.getValue());
	    }
	    System.out.println("----->");
	    for(String key: hashMap.keySet()){
	    	System.out.println(key+" : "+ hashMap.get(key));
	    }
	    
	    System.out.println("------------------------");
		System.out.println(hashMap);
		
		TreeMap<String, Integer> treeMap=new TreeMap<>();
		treeMap.put("Maths", 89);
		treeMap.put("English", 44);
		treeMap.put("Hindi", null);
		treeMap.put("english", 77);
		//In treeMap we can use only one key value as null it gives null pointer exception
		treeMap.put("social", null);
		//treeMap.put(null, null);
		//treeMap.put(null, 2);
		
		System.out.println(treeMap);
		
		LinkedHashMap<String, Integer> linkedHashMap=new LinkedHashMap<>();
		linkedHashMap.put("Maths", 89);
		linkedHashMap.put("English", 44);
		linkedHashMap.put("Hindi", null);
		linkedHashMap.put("english", 77);
		linkedHashMap.put("social", null);
		linkedHashMap.put(null, null);
		linkedHashMap.put(null, 2);
		
		System.out.println(linkedHashMap);
		
		Driver driver1=new Driver(1,"Mohan", 100.53);
		Driver driver2=new Driver(2,"Kalki", 534.56);
		Driver driver3=new Driver(3,"Raju", 635.66);
		
		Map<Integer, Driver> driver=new HashMap<Integer, Driver>();
		driver.put(driver1.id, driver1);
		driver.put(driver2.id, driver2);
		driver.put(driver3.id, driver3);
	
	  System.out.println(driver);
	  System.out.println(driver.get(4));//null as no input
	  System.out.println(driver.get(2));
	}
	

}



class Driver{
	
	int id;
	String name;
	Double distaceTravelled;
	
	public Driver(){
		
	}
	public Driver(int id,String name, Double distanceTravelled) {
		super();
		this.id=id;
		this.name=name;
		this.distaceTravelled=distanceTravelled;
	}
	
	public String toString() {
  return "Driver[id=" +id+", name="+name+", distanceTravelled ="+distaceTravelled+" ]";
		}
	
	
}
