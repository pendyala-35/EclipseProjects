package tasks;

public class LeetCode5 {
	public static void main(String[] args) {
		LeetCode5 l=new LeetCode5();
		int res=l.distanceTraveled(9, 1);
		System.out.println(res);
	}
		 public int distanceTraveled(int mainTank, int additionalTank) {
		        int dis=0,i=1;
		         while(mainTank>0){
		            if(i%5==0){
		                mainTank+=additionalTank;
		                additionalTank--;
		            }
		            dis=dis+10;
		            mainTank--;
		            i++;
		           
		   }
		    return dis;
		    }
	}


