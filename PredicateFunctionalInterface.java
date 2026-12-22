package LambdaExpressions;
import java.util.function.Predicate;
public class PredicateFunctionalInterface {
	public static void main(String[] args) {
		Predicate<Integer> Checkodd = n->n%3==0;
		System.out.println(Checkodd.test(10));
	System.out.println(Checkodd.test(30));
	}

}
