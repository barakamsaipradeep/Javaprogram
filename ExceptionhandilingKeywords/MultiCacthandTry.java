package day7oflearning;

public class MultiCacthandTry {
	public static void main(String[] args) {
		try {
			System.out.println("outer Block");

			try {
				int a = 10 / 0;
			} catch (ArithmeticException e) {
				System.out.println("inner block");
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println();
			}
		}finally {
			System.out.println("code executed!!");
		}
	}
}
