package global;
import java.util.*;
public class Mapinterface {
public static void main(String[] args) {
	HashMap<Integer,String>n=new HashMap<>();
	n.put(101,"sathvik");
	n.put(102,"guru");
	n.put(103,"rama");
	System.out.println(n);
	System.out.println(n.get(101));
	n.remove(101);
	System.out.println(n);
	System.out.println(n.size());
	System.out.println(n.containsKey(102));
}
}
