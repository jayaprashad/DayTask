
package interfaces;



class Circle implements DrawableTest1 {
    public void draw() {
        System.out.println("Drawing a circle.");
    }
}

public class DrawableTest {
    public static void main(String[] args) {
        Circle d = new Circle();
        d.draw();
    }
}
