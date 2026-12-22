package streamapimethods;

import java.util.*;
import java.util.stream.Collectors;

public class Streamcollectors {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(10,20,30,40,50);
	String result=number.stream()
			.filter(n->n>30)
			.map(String::valueOf)
	.collect(Collectors.joining(" "));
	System.out.println(result);
}
}
