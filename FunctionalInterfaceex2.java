package LambdaExpressions;
import java.util.function.Predicate;
public class FunctionalInterfaceex2 {
	public static void main(String[] args) {
		Predicate<Integer>result =marks->marks>=10;
		System.out.println("Student1:"+result.test(30));
		System.out.println("Student2:"+result.test(50));
	}

}
