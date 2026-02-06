package tasks;

public class Prac1 {
	public static void main(String[] args) {
		Prac1 p=new Prac1();
		int finall=p.totalMoney(20);
		System.out.println(finall);
		
		
	}
		 public int totalMoney(int n) {
		        int result=0,org=0,temp=0;
		        
		        for(int i=1;i<=n;i++){
		            if(i%8==0){
		                temp=temp+1;
		                org=temp;
		            }
		          org++;
		          result=result+org;
		        }
		       
		 return result;
	}

}
