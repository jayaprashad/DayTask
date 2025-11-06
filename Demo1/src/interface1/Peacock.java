package interface1;

public class Peacock implements Birds {

	@Override
	public void eat() {
		System.out.println("it eats flowers");
		
	}

	@Override
	public void fly() {
		System.out.println("fly fast");
		
	}
public static void main(String[] args) {
	Peacock p=new Peacock();
	p.eat();
	p.fly();
}
}
