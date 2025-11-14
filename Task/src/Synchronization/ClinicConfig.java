import java.io.*;

class ClinicConfig implements Serializable {
    static String hospitalName = "City Clinic";

    public static synchronized void saveConfig() throws Exception {
        ObjectOutputStream oos =
            new ObjectOutputStream(new FileOutputStream("config.dat"));
        oos.writeObject(hospitalName);
        oos.close();
        System.out.println("Config saved.");
    }
}
