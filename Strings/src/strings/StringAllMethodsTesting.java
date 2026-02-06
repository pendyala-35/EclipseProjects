package strings;

public class StringAllMethodsTesting {
	
	public static void main(String[] args) {
		
		
		String s="Mohana";//This is called as String literal
		String s2="Mohan sai";
		String s4="   hello   ";
		//IF we create a String literals it will stores in String constant pool in heap
		
		String s1=new String("Mohana");//This is called as String object
		//These Object Strings are stored in Heap
		
		System.out.println(s==s1);// we we use "==" it will check the references
		System.out.println(s.equals(s1));// if we use .equals it will check the content
		
		
		System.out.println(s.charAt(3));
		//Here method charAt is use to find the character at given index
		
		System.out.println(s.length());
		//Here length method provides the length of the given String
		
		System.out.println(s.toUpperCase());
		//Here toUppercase will change the current string to upper same
		
		System.out.println(s.toLowerCase());
		//here toLowercase is used to convert the given String to lower case
		
		System.out.println(s.lastIndexOf("a"));
		//Here it will check the given character from end
		
		System.out.println(s.isEmpty());
		//here it will check if the given String is empty or "" or not
		
		System.out.println(s.startsWith("M"));
		//here it will check if the given String is starting with given character or not
		
		System.out.println(s.endsWith("a"));
		//here it will check if the given string is ends with given character or not
		
		
		String[] s3=s2.split(" ");
		System.out.println(s3[1]);
		//here Split will divide the given String with the given regex
		
		System.out.println(s.concat(s2));
		//Here the concat will use to add two strings
		
		System.out.println(s.indexOf("M"));
		//here this method will check if the given String starting with given character or not
		
		System.out.println(s4.trim());
		//Here this method will remove the unwanted spaces at the start and end of the string
		
		System.out.println(s.replace("a", "e"));
		//here this method is used to replace the given word with present word
		
		System.out.println(s.equalsIgnoreCase(s1));
		//here this method will check the content in the given 2 string irrespective of case either upper or lower
		
		
	}

}
