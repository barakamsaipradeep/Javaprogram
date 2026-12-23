package exceptionhandiling;

public class Exceptionex1 {
	public static void main(String[] args) {
		try {
			int a = 35;
			int b = 0;
			int f = a / b;
			System.out.println(f);
		
		} catch (Exception e) {
			System.out.println("can't divide by zero");
			System.out.println(e.getMessage());
		}
	}	
}