//46.	Write a Java program to write some lines of text to file using character stream
import java.io.*;
public class WriteCharStream {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        try {
            FileWriter fw = new FileWriter("output.txt");
            fw.write("Hello this is first line in  Dipu's file..\n");
            fw.write("Hello this is second line in Dipu's file..\n");
            fw.write("Hello this is the last line in Dipu's file..\n");
            fw.close();
            System.out.println("Successfully written to the file");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
