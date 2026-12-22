package global;

interface clu {
	double add();

	double sub();
}

class A implements clu {
	public double add(double a, double b) {
		return a + b;
	}

	public double sub(double a, double b) {
		return a - b;
	}

	public double add() {
		return 0;
	}

	public double sub() {
		return 0;
	}
}

public class Calculator1 {
	public static void main(String[] args) {
		A c = new A();
		double a = c.add(10, 20);
		double b = c.sub(10, 10);
		System.out.println(a);
		System.out.println(b);
	}
}
