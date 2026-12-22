package Linkedlists;

import java.util.*;

public class Practicinglinkedhashmaps {

	public static void main(String[] args) {
	
		LinkedHashMap<Integer,String>s=new LinkedHashMap<>();
	
		s.put(101, "hidii");
	
		s.put(102, "lite");
	
	
		s.put(103, "kite");
	
	
		System.out.println(s);
	
		System.out.println("containsKey:"+s.containsKey(101));
	
		System.out.println("contains value inside:"+s.containsValue("kite"));
	
		System.out.println("totalsize:"+s.size());
	
		System.out.println("isanyempty:"+s.isEmpty());
	
		s.remove(101);
	
		System.out.println(s);
	
		s.replace(102, "mama");
	
		System.out.println(s);
	
		System.out.println("mainclasss:"+s.get(102));
	
		System.out.println("total:"+s.getOrDefault(102,"kite"));
	
		s.clear();
	
		System.out.println(s);
	
}
}
