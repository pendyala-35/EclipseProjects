package jdbc_practice;

public class JDBC_DML {
	
	public static void main(String[] args) throws ClassNotFoundException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("Driver called");
	}

}
