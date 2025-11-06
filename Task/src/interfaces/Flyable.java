package interfaces;

public class Flyable {
	

	interface Swimmable {
	    void swim();
	}

	class Duck implements  Swimmable {
	    public void fly() {
	        System.out.println("Duck flies.");
	    }

	    public void swim() {
	        System.out.println("Duck swims.");
	    }
	}

}
