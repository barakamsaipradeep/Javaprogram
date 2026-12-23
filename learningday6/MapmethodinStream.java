package day6;
import java.util.*;
public class MapmethodinStream {
public static void main(String[] args) {
	List<String> names=Arrays.asList("java","python","program");
	names.stream()
	.map(String::toUpperCase)
	.forEach(System.out::println);
}
}
