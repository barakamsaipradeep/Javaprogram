package day6;
import java.util.*;
public class Distinctmethod {
public static void main(String[] args) {
	List<Integer> numbers=Arrays.asList(10,20,20,10,30,40,50,60,50);
	numbers.stream()
	.distinct()
	.forEach(System.out::println);
}
}
