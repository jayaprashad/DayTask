public class PatientTest {
    public static void main(String[] args) {
        PatientSerializer ps = new PatientSerializer();

        new Thread(() -> {
            try { ps.savePatient(new Patient("John")); } catch(Exception e){}
        }).start();

        new Thread(() -> {
            try { ps.savePatient(new Patient("David")); } catch(Exception e){}
        }).start();
    }
}
