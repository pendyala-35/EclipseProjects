package tasks;

public class StudentConstructor {
	
	boolean canDrive;
	boolean progression;
	String studentName;
	int standard;
	int marks;
	int age;
	
	boolean progression() {
		if(marks>50) {
			progression=true;;
		}
		return progression;
	}
	
	boolean drive() {
		if(age>=18) {
			canDrive=true;
		}
		return canDrive;
	}
	 
	
	

}
