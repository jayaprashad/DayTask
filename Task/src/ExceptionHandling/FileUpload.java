import java.io.*;

public class FileUpload {
    public static void main(String[] args) {
        FileInputStream fis = null;

        try {
            fis = new FileInputStream("abc.txt"); // file may not exist
            int data = fis.read();
            System.out.println("File read successfully.");
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        catch (IOException e) {
            System.out.println("IO Error occurred.");
        }
        catch (SecurityException e) {
            System.out.println("Access denied.");
        }
        finally {
            try {
                if (fis != null) fis.close();
            } catch (Exception e) {
                System.out.println("Error closing file.");
            }
        }
    }
}
