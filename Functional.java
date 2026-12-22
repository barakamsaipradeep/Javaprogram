package LambdaExpressions;
import java.util.function.Function;
public class Functional {
public static void main(String[] args) {
	Function <Integer,Integer>n=i ->i*i;
	System.out.println(n.apply(2));
	System.out.println(n.apply(20));
}
}
