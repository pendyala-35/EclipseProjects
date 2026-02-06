package condtions;


public class ElseIfLadder {
	 public static void main(String[] args) {
		 
		 IfClass mark=new IfClass();
		 //here i am taking marks from IfClass means here i am creating an object here
		 //I am not importing the package because both are same package
		 if(mark.marks>=90) {
			 System.out.println("A Grade");
			 
		 }
		 else if (mark.marks>=75) {
			 System.out.println("B Grade");
		 }
		 else if( mark.marks>=60) {
			 System.out.println("C Grade");
		 }
		 else {
			 System.out.println("Fail");
		 }
		 
	}

}
