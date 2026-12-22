package LambdaExpressions;
interface Message{
	void display(String name);
public class InterfaceLambda {
	public static void main(String[] args) {
		Message m= name->{
			System.out.println("Welcome to"+name);
		};
		m.display("java");
	}
}
}