
package inheritance;

public class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car is starting...");
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.start(); // Calls overridden method in Car
    }
}
