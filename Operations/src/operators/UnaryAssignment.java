package operators;

public class UnaryAssignment {
	
	public static void main(String[] args) {
		
		int Marks=35;
		
		String grade= Marks>=90? "A Grade" : (Marks<90 && Marks>=70)? "B grade" : (Marks<70 && Marks>=50)?"C grade": "Fail"; 
	
	
	  System.out.println(grade);
	}
	
	

}
