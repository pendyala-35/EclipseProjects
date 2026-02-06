package QuizQuestionFromChrome;

import java.util.ArrayList;
import java.util.List;

public class Quiz2 {
	public static void main(String args[]){
		List nums = new ArrayList(3);
		nums.add(new Integer(1));
		nums.add(new Integer(2));
		nums.add(0, nums.get(1));

		Object x = nums.get(0);
		Object y = nums.get(2);

		if (x == y)
		System.out.println(x + " is equal to " + y);
		else
		System.out.println(x + " is NOT equal to " + y);
		}

}
