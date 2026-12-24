package day7oflearning;
public class MultiCatchBlock {
public static void main(String[] args) {
	try {
		int a=10/0;
		int arr[]= {10,20,30,40,50};
		System.out.println(arr[5]);
	}
	catch(ArithmeticException e) {
		System.out.println("Arithmetic exception");
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println(e.getMessage());
	}
	catch(Exception e) {
		System.out.println("General Error");
	}
}
}
