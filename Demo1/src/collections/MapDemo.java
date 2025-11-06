package collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;

public class MapDemo {
//public static void main(String[] args) {
//	HashMap h=new HashMap();
//	h.put(3, "Apple");
//	h.put('x',10.55 );
//	h.put(1,"Mango");
//	h.put(3,"Orange");
//	System.out.println(h.get(3));
//	System.out.println(h.remove(3));
//	System.out.println(h);
//	
//}
	public static void main(String[] args) {
		HashMap<Integer,String>h=new HashMap<Integer,String>();
		h.put(3, "Apple");
		h.put(5,"watermelon" );
		h.put(1,"Mango");
		h.put(6,"Orange");
		//System.out.println(h.get(3));
		//System.out.println(h.remove(3));
          Set<Integer> s =h.keySet();
		System.out.println(s);
		
	}
}
