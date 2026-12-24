package day7oflearning;

class InsufficientBalanceException extends Exception {
	InsufficientBalanceException(String message) {
		super(message);
	}
}

public class InsufficientBalanceException111 {
	static void withdraw(int amount, int balance) throws InsufficientBalanceException {

		if (amount > balance) {
			throw new InsufficientBalanceException("insufficicent balance");

		}
		System.out.println("withdraw is completed");
	}

	public static void main(String[] args) {
		int balance = 1000;
		try {
			withdraw(balance, 5000);
		} catch (InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}

}
