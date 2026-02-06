package array_programs;

import java.util.Arrays;

public class FindingTheDuplicateInAnArray {
//	
//	public static void main(String[] args) {
//		
//		int num[]= {1,2,3,5,1,4,4};
////		int num1[] =new int[7],temp=0;
//		
//		for(int i=0;i<num.length;i++) {
//			for(int j=i+1;j<num.length;j++) {
//				if(num[i]==num[j]) {
////					num1[temp]=num[i];
////					temp++;
//					System.out.print(num[i]);
//				}
//				
//			}
//		}
//		
//		
//	}
	
	
	public static int[] findDuplicateElements(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return new int[0]; // Return an empty array if input is invalid or has no duplicates
        }

        int[] tempArray = new int[arr.length];
        int tempIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    boolean duplicateExists = false;
                    for (int k = 0; k < tempIndex; k++) {
                        if (tempArray[k] == arr[i]) {
                            duplicateExists = true;
                            break;
                        }
                    }
                    if (!duplicateExists) {
                        tempArray[tempIndex++] = arr[i];
                    }
                    break;
                }
            }
        }
        return Arrays.copyOf(tempArray, tempIndex);
    }

    public static void main(String[] args) {
        int[] inputArray = {1, 2, 3, 4, 2, 7, 8, 8, 3};
        int[] duplicateElements = findDuplicateElements(inputArray);
        System.out.println("Duplicate elements: " + Arrays.toString(duplicateElements));
    }
	
	 
}
