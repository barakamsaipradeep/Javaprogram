package Linkedlists;
import java.util.*;
public class ForloopinLinkedhashmap {
	
	public static void main(String[] args) {
		LinkedHashMap <Integer,String> name=new LinkedHashMap<>();
		name.put(101, "kolli");
		name.put(102, "lite");
		name.put(103,"night");
		name.put(104,"rahul");
		
		System.out.println(name);
		
		Object[] kite=name.keySet().toArray();
		for(int i=0;i<kite.length;i++) {
			Integer key=(Integer)kite[i];
			String value=name.get(key);
			
			System.out.println("id:"+key+"value:"+value);
		}
		
		
		
		}
	}
