import java.io.*;

class Doctor implements Serializable {
    String name;
    Doctor(String n){ name = n; }

    public synchronized void serializeDoctor() throws Exception {
        ObjectOutputStream oos =
            new ObjectOutputStream(new FileOutputStream(name + ".dat"));
        oos.writeObject(this);
        oos.close();
        System.out.println("Saved Doctor: " + name);
    }
}
