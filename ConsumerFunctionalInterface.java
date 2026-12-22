package LambdaExpressions;
import java.util.function.Consumer;
public class ConsumerFunctionalInterface {
	public static void main(String[] args) {
		Consumer<String> d=name -> System.out.println("student:"+name);
		Consumer<Integer> d2=marks-> System.out.println("marks:2"+marks);
		d.accept("sai");
		d2.accept(20);
	}

}
