package tasks;

public class StudentConstructorMain {
	
	public static void main(String[] args) {
		StudentConstructor s1=new StudentConstructor();
		StudentConstructor s2=new StudentConstructor();
		
		s1.age=15;
		s1.marks=44;
		s1.standard=6;
		s1.studentName="Mohan";
		
		
		s2.studentName="Kalyan";
		s2.age=18;
		s2.standard=8;
		s2.marks=77;
		
		
		System.out.println("Age :"+s1.age);
		System.out.println("Name :"+s1.studentName);
		System.out.println("Marks :"+s1.marks);
		System.out.println("Standard :"+s1.standard);
		
		System.out.println(s1.studentName+" progressed to  next class :"+s1.progression());
		System.out.println(s1.studentName+" is eligible to drive drive :"+ s1.drive());
		
		System.out.println("Age :"+s2.age);
		System.out.println("Name :"+s2.studentName);
		System.out.println("Marks :"+s2.marks);
		System.out.println("Standard :"+s2.standard);
		
		System.out.println(s1.studentName+" progressed to  next class :"+s2.progression());
		System.out.println(s1.studentName+" is eligible to drive drive :"+ s2.drive());
		
	}

}
