public class ConfigTest {
    public static void main(String[] args) {
        new Thread(() -> { try { ClinicConfig.saveConfig(); } catch(Exception e) {} }).start();
        new Thread(() -> { try { ClinicConfig.saveConfig(); } catch(Exception e) {} }).start();
    }
}
