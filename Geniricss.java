package Linkedlists;

class Jimjam<Y> {
	private Y Value;

	public void setValue(Y Value) {
		this.Value = Value;
	}

	public Y getValue() {
		return Value;
	}
}

public class Geniricss {
	public static void main(String[] args) {
		Jimjam<Integer> b1 = new Jimjam<>();
		b1.setValue(100);
		System.out.println(b1.getValue());
		Jimjam<String> b2 = new Jimjam<>();
		b2.setValue("sai");
		System.out.println(b2.getValue());

	}
}
