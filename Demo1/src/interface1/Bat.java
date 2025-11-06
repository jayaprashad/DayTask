package interface1;

public class Bat implements Animal,Birds{

	@Override
	public void fly() {
		System.out.println("it fly fast");
		
	}

	@Override
	public void eat() {
		System.out.println("it eat insects");
		
	}

	@Override
	public void run() {
	System.out.println("it run slow");
		
	}
	public static void main(String[] args) {
		Bat b=new Bat();
		b.fly();
		b.eat();
		b.run();
	}

}
