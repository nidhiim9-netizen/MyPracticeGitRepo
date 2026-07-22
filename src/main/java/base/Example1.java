package base;

class A
{
	void disp() {
		System.out.println("this is A");
	}

}
class B extends A
{
	final void disp()
	{
		System.out.println("this is disp in class B");
	}
}
public class Example1 {
	public static void main(String args[])
	{
		A a=new B();
		a.disp();
	}
	
}
