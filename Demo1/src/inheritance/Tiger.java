package inheritance;

public class Tiger extends Animal {
void run() {
	System.out.println(" tiger run fast");
}
void eat() {
	super.eat();
	System.out.println("eat nonveg");
}
public static void main(String[] args) {
	Tiger t = new Tiger();
	t.run();
	t.eat();
	System.out.println(t.legs);
}
}
