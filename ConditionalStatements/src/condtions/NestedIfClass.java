package condtions;

public class NestedIfClass {
	static int age=34;
	 boolean hasLicense=false;
	public static void main(String[] args) {
		NestedIfClass n=new NestedIfClass();
		
		if(age>=18) {
			if(n.hasLicense) {
				System.out.println("You can drive");
			}
			else {
				System.out.println("You need license");
			}
		}
		else {
			System.out.println("You are not eligible to drive");
		}
	}

}
