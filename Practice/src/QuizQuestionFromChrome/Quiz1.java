package QuizQuestionFromChrome;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Quiz1 {
	public static void main(String args[]){
		List list = new LinkedList();
		list.add("["); 
		list.add("A");
        list.add("]");
		
		System.out.println(list);
		ListIterator it = list.listIterator();
		while(it.hasNext())
		{
		if ("[".equals(it.next()) || "]".equals(it.next()))
     	it.remove();
			
		else
		it.add("*");
		}
		System.out.println(list);
		}
}