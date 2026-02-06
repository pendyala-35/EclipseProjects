package array_programs;

public class FindingOutSmallestAndLargestInGivenArray {
	
	public static void main(String[] args) {
		
		
	 int arr[]= {1,2,0,88,99,4245};
	 
	 
	 int smallest=arr[0], largest=0;
	 
	 for(int i=0;i<arr.length;i++) {
		 if(arr[i]>largest) {
			 largest=arr[i];
		 }
		 if(arr[i]<smallest) {
			 smallest=arr[i];
		 }
	 }
	 System.out.println("Largest of given array is :"+largest);
	 System.out.println("Smallest of given array is :"+smallest);
	}

}
