//Write a Java program that writes line of text to file using byte stream
import java.io.FileOutputStream;
public class WriteByteStream {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        try {
            FileOutputStream fs = new FileOutputStream("outputbyte.txt");
            fs.write("Hello this is first line in  Dipu's file..\n".getBytes());
            fs.write("Hello this is second line in Dipu's file..\n".getBytes());
            fs.write("Hello this is the last line in Dipu's file..\n".getBytes());
            fs.close();
            System.out.println("Successfully written to the file");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
