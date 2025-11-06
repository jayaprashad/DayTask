package interface1;

public class Tiger implements Animal{

	@Override
	public void eat() {
		System.out.println("it eats non veg");
	}

	@Override
	public void run() {
		System.out.println("it run fast");
		
	}
	public static void main(String[] args) {
		Tiger t=new Tiger();
		t.run();
		t.eat();
		System.out.println("it has "+Animal.legs  + "legs");
	}

}
