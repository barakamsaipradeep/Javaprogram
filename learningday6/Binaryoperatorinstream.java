package day6;
import java.util.function.IntBinaryOperator;
public class Binaryoperatorinstream {
public static void main(String[] args) {
	IntBinaryOperator add=(a,b)->a+b;
	System.out.println(add.applyAsInt(20,20));
}
}
