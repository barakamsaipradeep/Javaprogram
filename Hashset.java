package global;
import java.util.*;
public class Hashset {
	public static void main(String[] args) {
		HashSet<String> name=new HashSet<>();
		name.add("kapil");
		name.add("manvi");
		name.add("buffalo");
		System.out.println(name);
		System.out.println(name.contains("manvi"));
		name.remove("manvi");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}
}
