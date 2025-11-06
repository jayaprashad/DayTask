package encapsulation;

public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getDetails() {
        return name + " costs ₹" + price;
    }
    public static void main(String[] args) {
		Product p=new Product("Soap",100.50);
		System.out.println( p.getDetails());
	}

}
