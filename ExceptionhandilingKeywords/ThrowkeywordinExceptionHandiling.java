package day7oflearning;
public class ThrowkeywordinExceptionHandiling {
	public static void main(String[] args) {
		
int age=19;
if(age<18){
		throw new ArithmeticException(
				"Not Elligible to vote"
				);
}
		System.out.println("eligible to vote");
}
}