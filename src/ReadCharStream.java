//47.	Write a Java program that reads contents of same file using character stream
import java.io.*;

public class ReadCharStream {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        try {
            FileReader fs = new FileReader("output.txt");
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
