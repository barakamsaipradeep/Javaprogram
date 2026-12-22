package LambdaExpressions;
public class Thread {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("hello");
		};
	//Thread t=new Thread();
		
		r.run();
}
}
