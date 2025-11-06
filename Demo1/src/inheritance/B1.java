package inheritance;
class A1{
	A1(){
		System.out.println("a consturctor");
	}
	A1(int x){
		System.out.println(x +"A");
	}
}

public class B1 extends A1{
   B1(){
	   System.out.println("b constructor");
   }
   B1(int x){
	   super(x);
	   System.out.println(x+"B");
   }
  class D1 extends A1{
		  D1(){
			  System.out.println("D constructor");
		  }
		  D1(int x){
			  System.out.println(x+"D");
		  }
	  }  
   
  public static void main(String[] args) {
	new B1();
}
 }
