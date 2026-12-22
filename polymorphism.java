package global;
class Calculator{
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,int b) {
		System.out.println(a+b);
		System.out.println("Calculator.add()");
	}
	void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}
}
public class polymorphism {
	public static void main(String[]args) {
		Calculator c=new Calculator();
		c.add(20);
			c.add(30);
			c.add(40);
		}
}
