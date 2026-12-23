package day6;
import java.util.stream.*;
public class Streamiterate {
	public static void main(String[] args) {
		Stream.iterate(0,n->n+1)
		.limit(21)
		.forEach(System.out::println);
	}

}
