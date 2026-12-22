package global;

class Animal1 {
	void sound() {
		System.out.println("animal make sounds");
	}
}

class Dog1 extends Animal1 {
	@Override
	void sound() {
		System.out.println("Dog runs");
	}
}

class Cat1 extends Animal1 {
	@Override
	void sound() {
		System.out.println("cat sleeps");
	}
}

public class runtimepolymorphism {
	public static void main(String[] args) {
		Animal1 a;
		a = new Dog1();
		a.sound();
		a = new Cat1();
		a.sound();

	}
}
