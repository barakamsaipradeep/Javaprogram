package LambdaExpressions;

import java.util.*;

public class Streamarraysmethod {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(10,20,30,40,50);
	number.stream()	
	.filter(n->n>30)
	.forEach(System.out::println);
}
}
