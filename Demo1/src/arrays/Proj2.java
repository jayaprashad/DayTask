package arrays;

import java.util.Scanner;

public class Proj2 {
    String[] arr;
    int size;

    void add(Scanner sc) {
        System.out.println("Enter number of elements:");
        size = sc.nextInt();
        arr = new String[size];

        for (int i = 0; i < size; i++) {
            System.out.println("Enter the product:");
            arr[i] = sc.next();
        }
    }

    // Method to display products
    void display() {
        System.out.println("Product list:");
        for (int i = 0; i < size; i++) {
            if (arr[i] != null) {
                System.out.println((i + 1) + ". " + arr[i]);
            }
        }
    }

    // Method to delete a product by name
    void delete(String productName) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (arr[i] != null && arr[i].equalsIgnoreCase(productName)) {
                arr[i] = null;
                found = true;
                System.out.println("Product '" + productName + "' deleted.");
                break;
            }
        }
        if (!found) {
            System.out.println("Product not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Proj2 obj = new Proj2();

        obj.add(sc);
        obj.display();

        System.out.println("Enter product name to delete:");
        String nameToDelete = sc.next();
        obj.delete(nameToDelete);

        obj.display();
    }
}
