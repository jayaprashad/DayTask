class PatientSerializer {
    public synchronized void savePatient(Patient p) throws Exception {
        ObjectOutputStream oos =
            new ObjectOutputStream(new FileOutputStream("patient.dat"));
        oos.writeObject(p);
        oos.close();
        System.out.println("Saved: " + p.name);
    }
}
