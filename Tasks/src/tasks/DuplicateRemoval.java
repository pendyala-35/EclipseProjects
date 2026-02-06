package tasks;

import java.util.ArrayList;

public class DuplicateRemoval {

	public static void main(String[] args) {
		//Here I am taking the generic's as integer for taking numbers
		ArrayList<Integer> arrayList = new ArrayList<Integer>();
		//Below I was mentioned the duplicates as well so we can check order of the output as well
		//As per the input order is 10,30,20,40,70,90.
		arrayList.add(10);//index 0
		arrayList.add(10);//duplicate
		arrayList.add(10);//duplicate
		arrayList.add(10);//duplicate
		arrayList.add(10);//duplicate
		arrayList.add(10);//duplicate
		arrayList.add(10);//duplicate
		arrayList.add(30);//index 1
		arrayList.add(20);//index 2
		arrayList.add(30);//duplicate
		arrayList.add(40);//index 3
		arrayList.add(20);//duplicate
		arrayList.add(70);//index 4
		arrayList.add(30);//duplicate
		arrayList.add(90);//index 5
		arrayList.add(40);//duplicate
		arrayList.add(20);//duplicate
		arrayList.add(20);//duplicate
		arrayList.add(30);//duplicate
		arrayList.add(40);//duplicate
		arrayList.add(20);//duplicate
		arrayList.add(30);//duplicate

		// Here I am printing the array list that we are given
		System.out.println("Given array list");
		System.out.println(arrayList);
		for (int i = 0; i < arrayList.size(); i++) {
			for (int j = i + 1; j < arrayList.size(); j++) {
				if (arrayList.get(i).equals(arrayList.get(j))) {
					arrayList.remove(j);
					/*
					 * Here I am reducing the "j" size by 1 because if we remove the duplicate
					 * character from the given array the size of the array is reduces so in that our
					 * j moves one index forward and it is not the expected behavior so I am reducing the count of j by 
					 *  "-1" for balancing the removal and size.
					 */
					j--;
				}
			}
		}
		// Here I am printing the array list after removing the duplicates
		System.out.println("Output ArrayList after removing the duplicates");
		System.out.println(arrayList);
		
		
		//If you check my code kindly please mention <em>#checked<em> in reply mail 
		System.out.println("If you check my code kindly please mention <em>#checked<em> in reply mail ");

	}

}
