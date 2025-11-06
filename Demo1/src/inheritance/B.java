package inheritance;
class A{
	A(){
		System.out.println("a consturctor");
	}
}

public class B extends A{
   B(){
	   System.out.println("b constructor");
   }
  public static void main(String[] args) {
	new B();
}
}
