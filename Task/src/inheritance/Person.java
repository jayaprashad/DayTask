
package inheritance;

public class Person {
    void walk() {
        System.out.println("Person walks.");
    }
}

class Employee extends Person {
    void work() {
        System.out.println("Employee works.");
    }
}

class Manager extends Employee {
    void manage() {
        System.out.println("Manager manages team.");
    }

    public static void main(String[] args) {
        Manager m = new Manager();
        m.walk();   // Inherited from Person
        m.work();   // Inherited from Employee
        m.manage(); // Manager's own method
    }
}
