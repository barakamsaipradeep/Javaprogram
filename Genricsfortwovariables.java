package Linkedlists;
class Wine<T,Y> {
	private T Value;
	private Y Value2;

	public void setValue(T Value,Y Value2) {
		this.Value = Value;
		this.Value2=Value2;
//		System.out.println(Value);
	}

	public T getValue() {
		return Value;
	}
	public Y getvalue() {
		return Value2;
	}
}

public class Genricsfortwovariables {
	public static void main(String[] args) {
		Wine<Integer, String> b1 = new Wine<>();
		b1.setValue(101,"kite");
		System.out.println("number:" +b1.getValue());
		System.out.println("value:" +b1.getvalue());
		
		

	}

}
