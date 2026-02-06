package QuizQuestionFromChrome;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamPractice {
	
	public static void main(String[] args) {
		
    //Even number from stream
	List<Integer> even =new ArrayList<>(Arrays.asList(1,2,3,4,5));
    List<Integer> sorted =even.stream().filter(n-> n%2==0).toList();
    System.out.println(sorted);
    
    
    //Odd number from stream
    List<Integer> odd=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
	List<Integer> sortByOdd= odd.stream().filter(o-> o%2!=0).toList();
    System.out.println(sortByOdd);
    
    //Given String to upper case conversion
    List<String> data=new ArrayList<String>(Arrays.asList("java","python","comedy","joke"));
    List<String> upper= data.stream().map(n-> n.toUpperCase()).toList();
    System.out.println(upper);
	 
    //To calculate the size of the given list
    List<String> data1=Arrays.asList("kalki","harish","kapil","Raju","kalki","harish","kapil","Raju");
    Long sorteddata= data1.stream().count();
    System.out.println(sorteddata);
    
   

}
}