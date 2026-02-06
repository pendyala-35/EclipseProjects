package tasks;

public class Polymorphism {
	public static void main(String[] args) {
		Polymorphism.pay();
Polymorphism.pay(1000);
	}
	
	static void pay() {
		System.out.println("This method is for cash on delivery");
	}
	static void pay(int upi) {
		int amount=1000;
		System.out.println("Total payable amount from UPIs:"+amount);
	}
	static void pay(String card) {
		card="Icici";
		System.out.println("You are paying money from the card :"+ card);
	}
	static int pay(String cardType, int amount) {
		cardType="HDFC";
		amount=999;
		System.out.println("You are paying from card :"+cardType);
		return amount;
	}
	static String pay(String wallet, String app) {
		wallet="Amazon";
		app="Amazon Prime";
		System.out.println("You are paying from app "+app+"and  "+wallet);
		
		return wallet;
	}

}
