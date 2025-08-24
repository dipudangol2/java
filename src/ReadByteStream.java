//49.	Write a Java program that reads contents of file using byte stream
import java.io.FileInputStream;

public class ReadByteStream {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        try {
            FileInputStream fs = new FileInputStream("outputbyte.txt");
            int i;
            while((i=fs.read()) != -1){
                System.out.print((char)i);
            }
            fs.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
