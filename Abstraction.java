package global;

abstract class Animal2 {
	abstract void sound();

	void eat() {
		System.out.println("Animals are good");
	}

}

class Dog2 extends Animal2 {
	void sound() {
		System.out.println("Dog drinks");
	}
}

class Cat2 extends Animal2 {
	void sound() {
		System.out.println("Cat speaks");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		Dog2 a = new Dog2();
		a.sound();
		a.eat();
		Cat2 c = new Cat2();
		c.sound();
	}
}
