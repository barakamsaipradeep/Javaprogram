package global;
import java.util.ArrayList;
public class Collectionofframework {
	public static void main(String[]args) {
		ArrayList<String> a=new ArrayList<>();
			a.add("sai");
			a.add("minus");
			a.add("pradeep");
			a.add("sunil");
			System.out.println("Students:"+a);
			System.out.println(a.get(3));
			a.set(2,"kiran");
			System.out.println("students:"+a);
			a.remove(3);
			System.out.println("Students:"+a);
			System.out.println("Students"+a.contains("vivek"));
		}
	}


