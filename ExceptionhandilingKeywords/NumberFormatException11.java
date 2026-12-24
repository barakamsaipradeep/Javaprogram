package day7oflearning;

public class NumberFormatException11 {
	public static void main(String[] args) {
		String name = "ABC";
		try {
			int number = Integer.parseInt(name);
			System.out.println(number);
		} catch (NumberFormatException e) {
			System.out.println("invalid number ");
			System.out.println(e.getMessage());
		}
	}
}
