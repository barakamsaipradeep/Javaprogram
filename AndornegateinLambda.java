package LambdaExpressions;
import java.util.function.Predicate;
public class AndornegateinLambda {
public static void main(String[] args) {
	Predicate<Integer> m1=n -> n>10;
	Predicate<Integer>m2=n -> n<50;
	System.out.println(m1.and(m2).test(20));
	System.out.println(m1.or(m2).test(46));
	System.out.println(m1.negate().test(37));
}
}
