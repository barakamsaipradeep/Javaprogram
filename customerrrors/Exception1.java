package customerrrors;

class InvalidAgeException extends RuntimeException {
	InvalidAgeException(String message) {
		super(message);
	}
}

public class Exception1 {
	static void checkAge(int age) {
		if (age < 18) {
			throw new InvalidAgeException("Age must be above 18");
		}
		System.out.println("registration is complete");
	}

	public static void main(String[] args) {
		try {
			checkAge(17);
		} catch (InvalidAgeException e) {
			// System.out.println(e.toString());
			System.out.println(e.getMessage());
		}
	}
}
