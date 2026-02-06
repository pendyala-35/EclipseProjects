package condtions;

public class Practice2 {
	public static void main(String[] args) {
		  
		
		int marks=76;
		
		switch (marks) {
		case 75:
		{
			int y=23;
			System.out.println(y);
			break;
		}
		//we can re-initiate the same variable if u keep the case in {} or else we can't able to use
		case 76:{
			int y=34;
			System.out.println(y);
			break;
		}
		default :
			System.out.println("Nothing");
			break;
		}
	}

}
