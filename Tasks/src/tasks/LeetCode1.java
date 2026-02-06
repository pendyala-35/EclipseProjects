package tasks;

public class LeetCode1 {
	public static void main(String[] args) {
		
		LeetCode1 l=new LeetCode1();
		int res=l.alternateDigitSum(10);
		System.out.println(res);
	}
		 public int alternateDigitSum(int n) {
		        int i=1,num=0,add=0;
		        while(n>0){
		            if(i%2==0){
		               add=((n%10)*(-1));
		               num=num+add;
		            }else {
		            add=n%10;
		           num=num+add;
		            }
		           i++;
		           n=n/10;
		        }
		        return num;
		    }
	}


