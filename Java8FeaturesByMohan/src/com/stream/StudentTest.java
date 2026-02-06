package com.stream;

import java.rmi.StubNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class StudentTest {
	
	public static void main(String[] args) {
		
		List<Integer> number=new ArrayList<>(Arrays.asList(10,25,44,52,55,47,5));
		
		//Here for retrieving the data from number we can use
		//for
		//for-each
		//Iterator or ListIterator
		//In streams we have forEach method, it expects a consumer interface(Its a functional interface)
		number.forEach((num)->System.out.println(num));
		
		//For printing even numbers from numbers
		System.out.println(number);
		List<Integer> even=number.stream().filter((num)->num%2==0).collect(Collectors.toList());
		System.out.println(even);
		
		//all match will check all the elements are satisfying the given condition or not
		boolean allMatch=number.stream().allMatch(n->n>=5);
		System.out.println(allMatch);
		System.out.println("_+_______+_+___________+_+___________+_+____________");
		
		//For printing odd numbers from numbers
		List<Integer> odd=number.stream().filter((num)->num%2!=0).collect(Collectors.toList());
		System.out.println(odd);
		
		long count=number.stream().filter(n->n%2==0).count();
		System.out.println("--------");
		System.out.println(count);
		
		//for sum
		int sum=number.stream().mapToInt(n->n).sum();
		System.out.println(sum);
		
		//Average
		Double average = number.stream().mapToInt(n->n).average().getAsDouble();
		System.out.println(average);
		
		//5 Divisible
		number.stream().filter((n)->n%5==0).forEach((n)->System.out.println(n));
		List<Integer> mutlipleOfFive=number.stream().filter((n)->n%5==0).collect(Collectors.toList());
		System.out.println(mutlipleOfFive);
		
		//for sorting the numbers we have direct sorted method in streams
		List<Integer> sorting=number.stream().sorted().toList();
		System.out.println(sorting);
		
		
		//min
		System.out.println("----");
		int min=number.stream().mapToInt(n->n).min().getAsInt();
		System.out.println(min);
		
		//for sorting in reverse order we will use comparator.reverseOrder()
		List<Integer> reverseSort=number.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(reverseSort);
		
		List<Student> students=new ArrayList<>();
		students.add(new Student(1,"Suresh", 100000));
		students.add(new Student(4,"Ramesh", 50000));
		students.add(new Student(3,"Karthik", 1000));
		students.add(new Student(2,"Kumar", 150000));
		
		System.out.println(students);
		
		//Here I am writing a filter for printing the students who has rank more 100000
		List<Student> highRank= students.stream().filter((student)-> student.studentRank>=100000).collect(Collectors.toList());
		System.out.println(highRank);
		
		//sort of students, here we need to write comparator class because JVM don't know how to sort the custom classes
		List<Student> studentSort=students.stream().sorted((e1,e2)-> Integer.compare(e1.studentId, e2.studentId)).toList();
		System.out.println(studentSort);
		
		//name sort
		List<Student> namesort=students.stream().sorted((e1,e2)-> e1.studentName.compareTo(e2.studentName)).toList();
		System.out.println(namesort);
		
		//RankSort
		List<Student> rankSort=students.stream().sorted((s1,s2)-> Integer.compare(s1.studentRank, s2.studentRank)).toList();
		System.out.println(rankSort);
		
		//I want to increase the rank of the students by 5000
		students.stream().map((s)->s.studentRank+5000).forEach(s->System.out.println(s));
		
		//Here after modifying I want to print all the list
		List<Student> modify=students.stream().map((s)-> new Student(s.studentId,s.studentName,s.studentRank+5000)).toList();
		System.out.println(modify);
	
	}

}
