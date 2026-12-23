package day6;
import java.util.function.Consumer;
class Demo{
	static void display(String name) {
		System.out.println(name);
	}
}
public class UsingConsumer {
	public static void main(String[] args) {
	Consumer<String>c=Demo::display;
	c.accept("java");
}
}