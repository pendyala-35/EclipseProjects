package tasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ListReverse {
	public static void main(String[] args) {
		
		ArrayList<Integer> sorting=new ArrayList<>(Arrays.asList(100,2,36,34,65,44));
		System.out.println(sorting);
		
		for(int i=0;i<sorting.size();i++) {
			for(int j=0;j<sorting.size()-i-1;j++) {
				if(!(sorting.get(j)<sorting.get(j+1)) ){
//					int temp=sorting.get(j);
//					sorting.set(j, sorting.get(j+1));
//					sorting.set(j+1, temp);
					Collections.swap(sorting, j, j+1);
				}
			}
		}
		System.out.println(sorting);
		
		Collections.sort(sorting);
		System.out.println(sorting);
		Collections.sort(sorting, Collections.reverseOrder());
		System.out.println(sorting);
	}

}
