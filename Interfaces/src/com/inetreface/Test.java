package com.inetreface;

public class Test {
	
	public static void main(String[] args) {
		
		Airtel a=new Airtel();
		a.recharge();
        a.calling();
        a.data();
        a.messaging();
        
        Jio j=new Jio();
        j.messaging();
        j.calling();
        j.data();
        j.recharge();
	}

}
