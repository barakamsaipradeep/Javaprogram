package LambdaExpressions;
interface Calculator12{
	int multiply(int a,int b);
}
public class LamdaExpressionWithoutcurlybrasis {
	public static void main(String[] args) {
		Calculator12 c=(a,b)-> a*b;
		System.out.println(c.multiply(10,10));
	}
}
