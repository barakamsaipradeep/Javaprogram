package day6;
import java.util.stream.*;
public class Streamgenerateex {
public static void main(String[] args) {
	Stream.generate(()->"java")
	.limit(5)
	.forEach(System.out::println);
}
}
