package tasks;

public class LeetCode2 {
	public static void main(String[] args) {
		LeetCode2 l=new LeetCode2();
		String res=l.categorizeBox(2909, 3968, 3272, 727);
		System.out.println(res);
	}
		 public String categorizeBox(int length, int width, int height, int mass) {
		        long vol=((long)length*(long)width*(long)height);
		        System.out.println(vol);
		        long volValue=(int) Math.pow(10, 9);
		        int massValue=(int)Math.pow(10, 4);
		        String result=null;
		        String volCheck = "NotBulky", massCheck="NotHeavy";
		        if((vol>=volValue )||(width>=massValue||height>=massValue||length>=massValue)){
		              volCheck="Bulky";
		         }
		         if(mass>=100){
		            massCheck="Heavy";
		         }
		         if(volCheck.equals("Bulky") && massCheck.equals("Heavy")){
		           result ="Both";
		         }
		         else if(!volCheck.equals("Bulky") && !massCheck.equals("Heavy")){
		            result="Neither";
		         }
		         else if(volCheck.equals("Bulky") && !massCheck.equals("Heavy")){
		            result="Bulky";
		         }
		         else if(!volCheck.equals("Bulky") && massCheck.equals("Heavy")){
		            result= "Heavy";
		         }
		         return result;
		}
	}


