package tasks;

public class Leetcode3 {
	public static void main(String[] args) {
		Leetcode3 l=new Leetcode3();
		int res=l.alternateDigitSum(521);
		System.out.println(res);
	}
	 public int alternateDigitSum(int n) {
	        int rev=0, sign=0,i=1;
	        while(n>0){
	            rev=rev*10+(n%10);
	            n=n/10;
	        }
	        while(rev>0){
	            if(i%2==0){
	                sign=sign+(rev%10*(-1));
	                rev=rev/10;
	            }
	            else{
	               sign=sign+rev%10;
	               rev=rev/10;
	           }
	          i++;
	           }
	        return sign;
	}

}
