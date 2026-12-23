package day6;
import java.util.*;
public class SortedandSortedcomparator {
public static void main(String[] args) {
	List<Integer> numbers=Arrays.asList(9,8,7,4,2,1,5);
	numbers.stream()
	.sorted()
	.forEach(System.out::println);
	System.out.println("/n");
	numbers.stream()
	.sorted(Comparator.reverseOrder())
	.forEach(System.out::println);
	
}
}
