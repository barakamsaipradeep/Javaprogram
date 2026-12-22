package Linkedlists;
import java.util.*;
public class Treesetex {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(10);
		marks.add(20);
		marks.add(40);
		marks.add(60);
		marks.add(80);
		System.out.println(marks);
		
		int low=marks.lower(20);
		System.out.println(low);
		
		int high=marks.higher(60);
		System.out.println(high);
		
	}

}
