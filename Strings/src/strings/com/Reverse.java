package strings.com;

public class Reverse {
	
	public static void main(String[] args) {
		 String s="Java";
		 String rev ="";
		 //In string we can't use reverse directly 
		 //But string buffer and String Builder will provide reverse
		 for(int i=s.length()-1;i>=0;i--) {
			 rev=rev+s.charAt(i);
		 }
		 System.out.println(rev);
		 
		 //But string buffer and String Builder will provide reverse
		 StringBuffer s1=new StringBuffer("Mohana venkata sai");
		 System.out.println(s1.reverse());
		 
		 //But string Builder and String Builder will provide reverse
		 StringBuilder s2=new StringBuilder("Mohan");
		 System.out.println(s2.reverse());
	}

}
