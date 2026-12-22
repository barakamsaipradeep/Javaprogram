package LambdaExpressions;
import java.util.function.Predicate;
public class AndMethodinpredicate {
	public static void main(String[] args) {
		Predicate<Integer>runs=marks->marks>=10;
		Predicate<Integer>run=marks->marks>=50;
		System.out.println(run.and(runs).test(20));
		System.out.println(run.and(runs).test(9));
		System.out.println(run.or(runs).test(27));
	}

}
