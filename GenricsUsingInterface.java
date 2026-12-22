package Linkedlists;
interface Data<T>{
	void display(T value);
}
class MyData<T> implements Data<T>{
	public void display(T value) {
		System.out.println(value);
	}
}
public class GenricsUsingInterface {
	public static void main(String[] args) {
		MyData<Integer> b1=new MyData<>();
		b1.display(100);
		MyData<String> b2=new MyData<>();
		b2.display("a");
		

		
	}

}
