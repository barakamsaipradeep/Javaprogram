package LambdaExpressions;
import java.util.function.Function;
public class AndthenComposemethods {
public static void main(String[] args) {
	Function<Integer,Integer> p1= t-> t+10;
	Function<Integer,Integer> p2=t-> t*3;
	System.out.println(p1.andThen(p2).apply(3));
	System.out.println(p1.compose(p2).apply(4));
}
}
