public class DoctorTest {
    public static void main(String[] args) {
        Doctor d1 = new Doctor("Ravi");
        Doctor d2 = new Doctor("Anita");

        new Thread(() -> { try { d1.serializeDoctor(); } catch(Exception e){} }).start();
        new Thread(() -> { try { d2.serializeDoctor(); } catch(Exception e){} }).start();
    }
}
