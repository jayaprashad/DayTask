package collections;


import java.util.*;


public class ListDemo {

ArrayList<Employeee> al;

public ArrayList<Employeee> addAndViewAllEmployeee()

{

al=new ArrayList<Employeee>();

al.add(new Employeee(101,"Vijay",45000));

al.add(new Employeee(102,"Karthik",56000));

al.add(new Employeee(103,"Praveen",66000));

return al;

}
public Employeee viewEmployeeeById(int empid)

{
	Employeee eb=new Employeee();
	for(Employeee e:al){
		if(e.getEmpid()==empid)
		{
			eb=e;
		}
	}
	return eb;
}

public static void main(String[] args) {

ListDemo ld=new ListDemo();

ArrayList<Employeee> allEmp=ld.addAndViewAllEmployeee();

allEmp.forEach(e->{System.out.println(e.getEmpid()+" "+e.getEmpname()+" "+e.getEmpsal());});

Employeee emp=ld.viewEmployeeeById(102);

System.out.println(emp.getEmpid()+" "+emp.getEmpid()+" "+emp.getEmpid());

}

}