package day6;
import java.util.*;
public class MinorMax {
public static void main(String[] args) {
	List<Integer> numbers=Arrays.asList(50,20,3,4);
	int min=numbers.stream()
	.min(Integer::compareTo)
	.orElseThrow();
	System.out.println(min);
	int mix=numbers.stream()
			.max(Integer::compareTo)
			.orElseThrow();
	System.out.println(mix);
}
}
