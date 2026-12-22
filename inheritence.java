package global;
//class A{
//	void run() {
//	
//	}
//}
//public class inheritence {
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
//
//}
//class A{
//	int num=40;
//	void simple() {
//		System.out.println("fun");
//	}
//}
//class B extends A{
//	int num=90;
//	void kummar() {
//		System.out.println("mental");
//		System.out.println(super.num);
//	}
//}
//public class inheritence{
//	public static void main (String[]arg){
//	B s=new B();
//	s.simple();
//	s.kummar();
//	}
//	}
class Animal{
	void grass() {
		System.out.println("animals are good");
	}
}
class Dog extends Animal{
	void rice () {
		System.out.println("dog can walk");
	}
}
class Cat extends Animal{
	void milk() {
		System.out.println("drink milk");
	}
}
public class inheritence{
	public static void main (String[]arg){
		Dog d=new Dog();
		d.grass();
		d.rice();
		Cat g=new Cat();
		g.milk();
		g.grass();
		}
	}


