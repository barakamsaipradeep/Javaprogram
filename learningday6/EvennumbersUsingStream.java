package day6;
import java.util.stream.*;
import java.util.*;
public class EvennumbersUsingStream {
public static void main(String[] args) {
	List<Integer> numbers=Arrays.asList(10,20,30,40,50,56,68);
	numbers.stream()
	.filter(n ->n%2 == 0)
	.forEach(System.out::println);

}
}
