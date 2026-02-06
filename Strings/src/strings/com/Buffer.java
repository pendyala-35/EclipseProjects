package strings.com;

public class Buffer {
	
	public static void main(String[] args) {
		
		
		StringBuffer stringBuffer=new StringBuffer("Mohan");
		//As a replacement of concatenation we use append
		stringBuffer.append(" Sai");
		System.out.println(stringBuffer);
		
		//We insert something in between by using an index number
		stringBuffer.insert(5,  ",");
		System.out.println(stringBuffer);
		
		//We can replace the substring as well
		stringBuffer.replace(7, 11, "Pendyala");
		System.out.println(stringBuffer);
		
		//we have delete method as well
		stringBuffer.delete(5, 6);
		System.out.println(stringBuffer);
		
		//we can use length as well
		System.out.println(stringBuffer.length());
		
		//we can use append as well
		stringBuffer.append("12345678");
		System.out.println(stringBuffer);
		System.out.println(stringBuffer.length());
		
		//for capacity
		System.out.println(stringBuffer.capacity());
		
		
	}

}
