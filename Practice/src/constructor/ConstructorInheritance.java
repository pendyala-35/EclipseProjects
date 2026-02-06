package constructor;

class Parent{
	public Parent()
	{
		System.out.println("This is parent class constructor");
	}
	public void hello()
{
		System.out.println("This is an Hello method in Prent class");
}
}
class Child extends Parent{
	public Child() {
		System.out.println("This is child class constructor");
	}
	public void hello() {
		System.out.println("This is the Hello method in Child class means it is overrided");
	}
	public int hello(int num) {
		return num;
	}
}
class GrandChild extends Child{
	public GrandChild()
{
		System.out.println("This is Grand Child constructor");}
}


public class ConstructorInheritance {
	public static void main(String[] args) {
		GrandChild g=new GrandChild();
		g.hello();
		System.out.println(g.hello(20));
	}

}
