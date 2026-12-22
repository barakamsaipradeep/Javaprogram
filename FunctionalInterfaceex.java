package LambdaExpressions;
@FunctionalInterface
interface Aessage{
	void show();
}
public class FunctionalInterfaceex {
public static void main(String[] args) {
	Aessage m=new Aessage() {
		public void show() {
			System.out.println("i am pradeep");
		}
	};
	m.show();
}
}
