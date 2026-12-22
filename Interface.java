package global;
//interface Animal5{

//	void sound();
//	void sing();
//	}
//class Cow implements Animal5{
//	public void sound() {
//		System.out.println("cow eats grass");
//	}
//	public void sing() {
//		System.out.println("cow sings songs");
//	}
//}
//public class Interface {
//	public static void main(String[] args) {
//	Cow c=new Cow();
//	c.sound();
//	c.sing();
//	
//	}
//
//}

interface Grass {
	void sings();

	void turns();
}

class Dragon implements Grass {
	public void sings() {
		System.out.println("Dragon barks");
	}

	public void turns() {
		System.out.println("Grass turns green");
	}
}

public class Interface {
	public static void main(String[] args) {
		Dragon m = new Dragon();
		m.sings();
		m.turns();

	}
}
