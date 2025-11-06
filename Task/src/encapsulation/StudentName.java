
package encapsulation;

public class StudentName {
    private String name;

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Getter method
    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        StudentName student = new StudentName();
        student.setName("Arjun");
        System.out.println("Student Name: " + student.getName());
    }
}
