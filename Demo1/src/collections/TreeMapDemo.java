package collections;

import java.util.LinkedHashMap;
import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
		TreeMap h=new TreeMap();
		h.put(3, "Apple");
		h.put(2,10.55 );
		h.put(1,"Mango");
		h.put(5,"Orange");
		//System.out.println(h.get(3));
		//System.out.println(h.remove(3));
		System.out.println(h);
		
	}
}
