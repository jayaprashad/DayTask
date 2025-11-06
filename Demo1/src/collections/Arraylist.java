package collections;

import java.util.*;

public class Arraylist {
public static void main(String[] args) {
	Employee e1=new Employee();
	e1.setEid(100);
	e1.setEname("arjun");
	e1.setEsal(35000);
	
	
	Employee e2=new Employee();
	e2.setEid(101);
	e2.setEname("abinov");
	e2.setEsal(45000);
	
	
	Employee e3=new Employee();
	e3.setEid(103);
	e3.setEname("zahir");
	e3.setEsal(55000);
	
	
	
	
	ArrayList<Employee> a=new ArrayList<Employee>();
	a.add(e1);
	a.add(e2);
	for(Employee s:a) {
		System.out.println(s);
	}
}
}