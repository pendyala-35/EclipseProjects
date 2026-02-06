package com;

public class Test {
	
	public static void main(String[] args) {
		
		
		Interface3 interface3=new Impl();
		interface3.sayBye();
        interface3.sayBye();
        System.out.println(interface3.defaultMethod());
        interface3.defaultMethod1();
        Interface3.staticMethod();
        System.out.println(Interface3.staticMethod2());
	}

}
