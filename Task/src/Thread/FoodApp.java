public class FoodApp {
    public static void main(String[] args) {
        new StatusThread().start();
        new TimeThread().start();
    }
}
